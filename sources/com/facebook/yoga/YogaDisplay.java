package com.facebook.yoga;

/* loaded from: classes12.dex */
public enum YogaDisplay {
    FLEX(0),
    NONE(1);

    private final int mIntValue;

    YogaDisplay(int i16) {
        this.mIntValue = i16;
    }

    public static YogaDisplay fromInt(int i16) {
        if (i16 == 0) {
            return FLEX;
        }
        if (i16 == 1) {
            return NONE;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
