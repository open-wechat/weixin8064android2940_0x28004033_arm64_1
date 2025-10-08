package com.facebook.yoga;

/* loaded from: classes14.dex */
public enum YogaJustify {
    FLEX_START(0),
    CENTER(1),
    FLEX_END(2),
    SPACE_BETWEEN(3),
    SPACE_AROUND(4),
    SPACE_EVENLY(5);

    private final int mIntValue;

    YogaJustify(int i16) {
        this.mIntValue = i16;
    }

    public static YogaJustify fromInt(int i16) {
        if (i16 == 0) {
            return FLEX_START;
        }
        if (i16 == 1) {
            return CENTER;
        }
        if (i16 == 2) {
            return FLEX_END;
        }
        if (i16 == 3) {
            return SPACE_BETWEEN;
        }
        if (i16 == 4) {
            return SPACE_AROUND;
        }
        if (i16 == 5) {
            return SPACE_EVENLY;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
