package com.facebook.yoga;

/* loaded from: classes.dex */
public enum YogaDimension {
    WIDTH(0),
    HEIGHT(1);

    private final int mIntValue;

    YogaDimension(int i16) {
        this.mIntValue = i16;
    }

    public static YogaDimension fromInt(int i16) {
        if (i16 == 0) {
            return WIDTH;
        }
        if (i16 == 1) {
            return HEIGHT;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
