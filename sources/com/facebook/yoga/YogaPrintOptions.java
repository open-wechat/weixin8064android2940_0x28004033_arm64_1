package com.facebook.yoga;

/* loaded from: classes.dex */
public enum YogaPrintOptions {
    LAYOUT(1),
    STYLE(2),
    CHILDREN(4);

    private final int mIntValue;

    YogaPrintOptions(int i16) {
        this.mIntValue = i16;
    }

    public static YogaPrintOptions fromInt(int i16) {
        if (i16 == 1) {
            return LAYOUT;
        }
        if (i16 == 2) {
            return STYLE;
        }
        if (i16 == 4) {
            return CHILDREN;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
