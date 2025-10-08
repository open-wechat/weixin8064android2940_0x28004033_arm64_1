package com.facebook.yoga;

/* loaded from: classes.dex */
public enum YogaLayoutType {
    LAYOUT(0),
    MEASURE(1),
    CACHED_LAYOUT(2),
    CACHED_MEASURE(3);

    private final int mIntValue;

    YogaLayoutType(int i16) {
        this.mIntValue = i16;
    }

    public static YogaLayoutType fromInt(int i16) {
        if (i16 == 0) {
            return LAYOUT;
        }
        if (i16 == 1) {
            return MEASURE;
        }
        if (i16 == 2) {
            return CACHED_LAYOUT;
        }
        if (i16 == 3) {
            return CACHED_MEASURE;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
