package com.tencent.mm.rfx;

import qa5.k;

/* loaded from: classes9.dex */
public class RfxPagSolidLayer extends RfxPagLayer {
    static {
        k.a("xlabeffect");
        nativeInit();
    }

    public RfxPagSolidLayer(long j16) {
        super(j16);
    }

    private static native void nativeInit();

    public native void setSolidColor(int i16);

    public native int solidColor();
}
