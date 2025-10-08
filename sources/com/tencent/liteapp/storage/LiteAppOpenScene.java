package com.tencent.liteapp.storage;

/* loaded from: classes8.dex */
public enum LiteAppOpenScene {
    INVALID(0),
    APP(1000),
    WEBVIEW(1001),
    LITEAPP(1002),
    WAAPP(1003),
    OPENSDK(1010),
    APPVIEW(1100),
    GAME(2001),
    SINGLECHAT(3001),
    GROUPCHAT(3002),
    TIMELINE(3003),
    CARDPREVIEW(3004),
    QRCODE(3101),
    URLSCHEMA(3202),
    STAR(3301),
    FLOAT(3302);

    private final int value;

    LiteAppOpenScene(int i16) {
        this.value = i16;
    }

    public static LiteAppOpenScene fromInt(int i16) {
        for (LiteAppOpenScene liteAppOpenScene : values()) {
            if (liteAppOpenScene.getValue() == i16) {
                return liteAppOpenScene;
            }
        }
        return INVALID;
    }

    public int getValue() {
        return this.value;
    }
}
