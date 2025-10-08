package com.facebook.yoga;

/* loaded from: classes.dex */
public enum YogaExperimentalFeature {
    WEB_FLEX_BASIS(0);

    private final int mIntValue;

    YogaExperimentalFeature(int i16) {
        this.mIntValue = i16;
    }

    public static YogaExperimentalFeature fromInt(int i16) {
        if (i16 == 0) {
            return WEB_FLEX_BASIS;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i16);
    }

    public int intValue() {
        return this.mIntValue;
    }
}
