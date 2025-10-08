package com.facebook.yoga;

/* loaded from: classes12.dex */
public enum YogaMeasureMode {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);

    private final int mIntValue;

    YogaMeasureMode(int i16) {
        this.mIntValue = i16;
    }

    public static YogaMeasureMode fromInt(int i16) {
        if (i16 == 0) {
            return UNDEFINED;
        }
        if (i16 == 1) {
            return EXACTLY;
        }
        if (i16 == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
