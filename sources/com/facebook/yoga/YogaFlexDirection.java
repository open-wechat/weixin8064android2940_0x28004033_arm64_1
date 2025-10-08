package com.facebook.yoga;

/* loaded from: classes14.dex */
public enum YogaFlexDirection {
    COLUMN(0),
    COLUMN_REVERSE(1),
    ROW(2),
    ROW_REVERSE(3);

    private final int mIntValue;

    YogaFlexDirection(int i16) {
        this.mIntValue = i16;
    }

    public static YogaFlexDirection fromInt(int i16) {
        if (i16 == 0) {
            return COLUMN;
        }
        if (i16 == 1) {
            return COLUMN_REVERSE;
        }
        if (i16 == 2) {
            return ROW;
        }
        if (i16 == 3) {
            return ROW_REVERSE;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
