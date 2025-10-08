package com.tencent.mm.plugin.facedetectlight.Utils;

/* loaded from: classes13.dex */
public class YTAGFaceReflectForWXJNIInterface {
    public static native String decrypt(String str, byte[] bArr, long j16);

    public static native byte[] encrypt(String str, String str2, long j16);

    public static native String faceMd5(byte[] bArr, long j16);

    public static native YTAGFaceReflectResult getEncodeString(String str);

    public static native String verifyDataToJpg(String str, String str2);
}
