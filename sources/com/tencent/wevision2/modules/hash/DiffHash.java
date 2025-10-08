package com.tencent.wevision2.modules.hash;

import com.tencent.wevision2.base.PixelBuffer;
import lf5.a;

/* loaded from: classes4.dex */
public class DiffHash {
    public String value;

    static {
        int i16 = a.f298062a;
    }

    public DiffHash(String str) {
        this.value = str;
    }

    public static native DiffHash makeFromImage(PixelBuffer pixelBuffer);
}
