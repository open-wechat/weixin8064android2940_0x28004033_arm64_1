package com.tencent.mm.plugin.fts.jni;

/* loaded from: classes9.dex */
public class FTSJNIUtils {
    public static native int countTokens(String str);

    public static native int icuInitialize(String str);

    public static native String icuTokenizer(String str);

    public static native void nativeInitFts(long j16, byte[] bArr);

    public static native int stringCompareUtfBinary(String str, String str2);
}
