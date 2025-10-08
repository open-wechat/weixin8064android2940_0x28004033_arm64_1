package com.github.henryye.nativeiv.comm;

import java.nio.ByteBuffer;
import w7.c;
import w7.g;

/* loaded from: classes8.dex */
public class NativeImageJni {

    /* renamed from: a, reason: collision with root package name */
    public long f25701a = 0;

    static {
        g.f389486a.d("NativeImageJni", "load library", new Object[0]);
        c.f389485a.loadLibrary("native-iv");
    }

    private native CommNativeBitmapStruct nativeDecodeNative(long j16, ByteBuffer byteBuffer, int i16, boolean z16);

    private native void nativeDestroy(long j16);

    private native long nativeInit();

    private native void nativeRecycleNative(long j16, long j17);

    public CommNativeBitmapStruct a(ByteBuffer byteBuffer, int i16, boolean z16) {
        long j16 = this.f25701a;
        if (j16 != 0) {
            return nativeDecodeNative(j16, byteBuffer, i16, z16);
        }
        return null;
    }

    public void b() {
        long j16 = this.f25701a;
        if (j16 != 0) {
            nativeDestroy(j16);
        }
    }

    public void c() {
        if (this.f25701a != 0) {
            throw new IllegalStateException("NativeImageJni not released last time");
        }
        this.f25701a = nativeInit();
    }

    public void d(long j16) {
        long j17 = this.f25701a;
        if (j17 != 0) {
            nativeRecycleNative(j17, j16);
        }
    }
}
