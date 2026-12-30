package com.cossplus;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class CossPlus implements ClientModInitializer {
    private static final String[] NAMES = {"Как на сервере", "Восход", "День", "Закат", "Ночь"};
    private static final long[] TIMES = {-1, 23000, 6000, 12500, 18000};
    private int mode = 0;

    @Override
    public void onInitializeClient() {
        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "Coss: время суток", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_J, "Coss Plus"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.world == null || client.player == null) return;
            while (key.wasPressed()) {
                mode = (mode + 1) % NAMES.length;
                client.player.sendMessage(Text.literal("Время: " + NAMES[mode]), true);
            }
            if (mode > 0) {
                client.world.setTime(client.world.getTime(), TIMES[mode], false);
            }
        });
    }
}
