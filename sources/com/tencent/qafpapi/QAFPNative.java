package com.tencent.qafpapi;

import eo.d0;

/* loaded from: classes15.dex */
public class QAFPNative {
    static {
        QAFPNative.class.getClassLoader();
        d0.n("wechatQAFP");
    }

    public static native int QAFPGetAudioFingerPrint(byte[] bArr);

    public static native int QAFPGetAudioFingerPrintTV(byte[] bArr);

    public static native int QAFPGetVersion();

    public static native int QAFPInit();

    public static native int QAFPProcess(byte[] bArr, int i16);

    public static native int QAFPProcessTV(byte[] bArr, int i16);

    public static native int QAFPRelease();

    public static native int QAFPReset();
}
