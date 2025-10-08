package com.facebook.yoga;

/* loaded from: classes12.dex */
public class YogaMeasureOutput {
    public static float getHeight(long j16) {
        return Float.intBitsToFloat((int) (j16 & (-1)));
    }

    public static float getWidth(long j16) {
        return Float.intBitsToFloat((int) ((j16 >> 32) & (-1)));
    }

    public static long make(float f16, float f17) {
        return Float.floatToRawIntBits(f17) | (Float.floatToRawIntBits(f16) << 32);
    }

    public static long make(int i16, int i17) {
        return make(i16, i17);
    }
}
