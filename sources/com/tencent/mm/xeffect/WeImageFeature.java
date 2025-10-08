package com.tencent.mm.xeffect;

import java.nio.Buffer;
import qa5.k;

/* loaded from: classes4.dex */
public class WeImageFeature {
    static {
        k.a("xlabeffect");
    }

    public static native float[] nApply(long j16, Buffer buffer, int i16, int i17);

    public static native long nInit(String str, int i16);

    public static native void nRelease(long j16);
}
