package com.tencent.mm.plugin.appbrand.zlib_ng_jni;

import eo.d0;

/* loaded from: classes.dex */
public class CRC32JNI {
    static {
        d0.n("luggage-zlib-ng");
    }

    private CRC32JNI() {
    }

    public static native long crc32(String str, int[] iArr);
}
