package com.tencent.mm.appbrand.commonjni;

import android.graphics.Bitmap;
import ek.d;

/* loaded from: classes8.dex */
public class BitmapUtilsJni {
    static {
        d.f221829a.loadLibrary("wxa-runtime-binding");
    }

    public static native int nativeCheckBitmapIsBlank(Bitmap bitmap, float f16, CheckBitmapIsBlankResultDetails checkBitmapIsBlankResultDetails);
}
