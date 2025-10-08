package org.webrtc;

import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class JniCommon {
    public static native void nativeAddRef(long j16);

    public static native ByteBuffer nativeAllocateByteBuffer(int i16);

    public static native void nativeFreeByteBuffer(ByteBuffer byteBuffer);

    public static native void nativeReleaseRef(long j16);
}
