package com.tencent.wevision2.modules.hash;

import com.tencent.wevision2.base.PixelBuffer;
import lf5.a;

/* loaded from: classes4.dex */
public class PDQHash {
    public int quality;
    public String value;

    static {
        int i16 = a.f298062a;
    }

    public PDQHash(String str, int i16) {
        this.value = str;
        this.quality = i16;
    }

    public static native PDQHash makeFromImage(PixelBuffer pixelBuffer, int i16);
}
