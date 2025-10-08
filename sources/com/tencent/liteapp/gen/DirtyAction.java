package com.tencent.liteapp.gen;

/* loaded from: classes.dex */
public enum DirtyAction {
    UNKNOWN(1),
    DUPLICATE_ACTION(2),
    MISSING_ACTION(3);

    private final int value;

    DirtyAction(int i16) {
        this.value = i16;
    }

    public static DirtyAction fromValue(int i16) {
        for (DirtyAction dirtyAction : values()) {
            if (dirtyAction.value == i16) {
                return dirtyAction;
            }
        }
        return values()[0];
    }

    public int getValue() {
        return this.value;
    }
}
