package com.tencent.mm.rfx;

import qa5.k;

/* loaded from: classes9.dex */
public class RfxPagTextLayer extends RfxPagLayer {
    static {
        k.a("xlabeffect");
        nativeInit();
    }

    public RfxPagTextLayer(long j16) {
        super(j16);
    }

    private static native void nativeInit();

    private native void setFont(String str, String str2);

    public native int fillColor();

    public native RfxPagFont font();

    public native float fontSize();

    public native void reset();

    public native void setFillColor(int i16);

    public void setFont(RfxPagFont rfxPagFont) {
        setFont(rfxPagFont.fontFamily, rfxPagFont.fontStyle);
    }

    public native void setFontSize(float f16);

    public native void setStrokeColor(int i16);

    public native void setText(String str);

    public native int strokeColor();

    public native String text();
}
