package com.facebook.yoga;

/* loaded from: classes.dex */
public enum YogaNodeType {
    DEFAULT(0),
    TEXT(1);

    private final int mIntValue;

    YogaNodeType(int i16) {
        this.mIntValue = i16;
    }

    public static YogaNodeType fromInt(int i16) {
        if (i16 == 0) {
            return DEFAULT;
        }
        if (i16 == 1) {
            return TEXT;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
