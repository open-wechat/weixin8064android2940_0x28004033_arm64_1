package com.tencent.liteav.videobase.utils;

import com.tencent.liteav.base.annotations.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("liteav::video")
/* loaded from: classes8.dex */
public class YUVReadTools {
    public static native void nativeReadYUVPlanesForByteArray(int i16, int i17, byte[] bArr);

    public static native void nativeReadYUVPlanesForByteBuffer(int i16, int i17, ByteBuffer byteBuffer);
}
