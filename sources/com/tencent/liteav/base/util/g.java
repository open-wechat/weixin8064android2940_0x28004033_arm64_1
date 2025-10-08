package com.tencent.liteav.base.util;

/* loaded from: classes13.dex */
public final class g {
    public static float a(float f16, float f17) {
        if (f16 < f17) {
            return f17;
        }
        if (f16 > 1.0f) {
            return 1.0f;
        }
        return f16;
    }

    public static int a(int i16, int i17, int i18) {
        return i16 < i17 ? i17 : i16 > i18 ? i18 : i16;
    }
}
