package com.tencent.mm.plugin.appbrand.media.encode;

import bv4.n0;
import fj1.g0;
import fj1.w0;

/* loaded from: classes13.dex */
public class M4aAudioFormatJni {
    static {
        ((w0) ((g0) n0.c(g0.class))).getClass();
        w0.aa();
    }

    public static native void closeM4aFile();

    public static native int createM4aFile(String str, int i16, int i17, int i18);

    public static native int writeAudioBuff(byte[] bArr, int i16);
}
