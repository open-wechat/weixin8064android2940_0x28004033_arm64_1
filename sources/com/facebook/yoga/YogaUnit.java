package com.facebook.yoga;

/* loaded from: classes14.dex */
public enum YogaUnit {
    UNDEFINED(0),
    POINT(1),
    PERCENT(2),
    AUTO(3);

    private final int mIntValue;

    YogaUnit(int i16) {
        this.mIntValue = i16;
    }

    public static YogaUnit fromInt(int i16) {
        if (i16 == 0) {
            return UNDEFINED;
        }
        if (i16 == 1) {
            return POINT;
        }
        if (i16 == 2) {
            return PERCENT;
        }
        if (i16 == 3) {
            return AUTO;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
