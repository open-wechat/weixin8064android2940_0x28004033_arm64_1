package com.tencent.mm.zoomimage.subsampling.internal;

/* loaded from: classes14.dex */
public abstract class x1 {
    public static final int a(long j16, long j17, float f16) {
        if (wa5.h.b(j16) || wa5.h.b(j17) || f16 <= 0.0f) {
            return 0;
        }
        int i16 = wa5.g.f390239c;
        int iPow = (int) Math.pow(2.0d, fi5.d.b((float) (Math.log(wa5.b.c(((int) (j16 >> 32)) / (((int) (j17 >> 32)) * f16), 1)) / fi5.a.f229611a)));
        if (iPow < 1) {
            return 1;
        }
        return iPow;
    }
}
