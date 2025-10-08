package com.tencent.mm.appbrand.v8;

import com.tencent.mm.sdk.platformtools.z;
import fk.o3;
import fk.u;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class NativeBufferJNI implements u {
    private long nativeInst = nativeCreate();

    static {
        int i16 = o3.f230061b;
    }

    private native void nativeBindTo(long j16, long j17, long j18);

    private native long nativeCreate();

    private native void nativeDestroy(long j16);

    private native int nativeGenerateId(long j16);

    private native byte[] nativeGetBuffer(long j16, int i16);

    private native ByteBuffer nativeGetDirectBuffer(long j16, int i16);

    private native void nativeReleaseDirectBuffer(ByteBuffer byteBuffer);

    private native void nativeSetBuffer(long j16, int i16, ByteBuffer byteBuffer);

    private native void nativeSetBufferForLegacyArray(long j16, int i16, byte[] bArr, int i17);

    public void bindTo(long j16, long j17) {
        nativeBindTo(this.nativeInst, j16, j17);
    }

    @Override // fk.u
    public void bufferStoreBindTo(long j16, long j17) {
        bindTo(j16, j17);
    }

    public void destroy() {
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j16 = this.nativeInst;
        if (j16 != 0) {
            nativeDestroy(j16);
            this.nativeInst = 0L;
        }
    }

    @Override // fk.u
    public int generateId() {
        return nativeGenerateId(this.nativeInst);
    }

    @Override // fk.u
    public ByteBuffer getBuffer(int i16, boolean z16) {
        if (z16) {
            return nativeGetDirectBuffer(this.nativeInst, i16);
        }
        byte[] bArrNativeGetBuffer = nativeGetBuffer(this.nativeInst, i16);
        if (bArrNativeGetBuffer == null) {
            return null;
        }
        return ByteBuffer.wrap(bArrNativeGetBuffer);
    }

    @Override // fk.u
    public void releaseDirectByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer == null || !byteBuffer.isDirect()) {
            String str = z.f182616a;
        } else {
            nativeReleaseDirectBuffer(byteBuffer);
        }
    }

    @Override // fk.u
    public void setBuffer(int i16, ByteBuffer byteBuffer) {
        if (byteBuffer == null || byteBuffer.capacity() == 0) {
            return;
        }
        if (byteBuffer.isDirect()) {
            nativeSetBuffer(this.nativeInst, i16, byteBuffer);
        } else {
            byte[] bArrArray = byteBuffer.array();
            nativeSetBufferForLegacyArray(this.nativeInst, i16, bArrArray, bArrArray.length);
        }
    }

    @Override // fk.u
    public boolean supportBufferStoreBindTo() {
        return true;
    }
}
