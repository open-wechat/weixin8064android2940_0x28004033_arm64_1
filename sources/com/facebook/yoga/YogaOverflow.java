package com.facebook.yoga;

/* loaded from: classes12.dex */
public enum YogaOverflow {
    VISIBLE(0),
    HIDDEN(1),
    SCROLL(2);

    private final int mIntValue;

    YogaOverflow(int i16) {
        this.mIntValue = i16;
    }

    public static YogaOverflow fromInt(int i16) {
        if (i16 == 0) {
            return VISIBLE;
        }
        if (i16 == 1) {
            return HIDDEN;
        }
        if (i16 == 2) {
            return SCROLL;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
