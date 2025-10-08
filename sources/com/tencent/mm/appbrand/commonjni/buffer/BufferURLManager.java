package com.tencent.mm.appbrand.commonjni.buffer;

import android.text.TextUtils;
import ek.h;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes8.dex */
public class BufferURLManager {

    /* renamed from: a, reason: collision with root package name */
    public volatile long f51287a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f51288b = new LinkedHashSet();

    public BufferURLManager() {
        this.f51287a = 0L;
        this.f51287a = nativeCreate();
        h.a("BufferURLManager", "BufferURLManager created %d", Long.valueOf(this.f51287a));
    }

    private static native void nativeBindTo(long j16, long j17, long j18);

    private native long nativeCreate();

    private static native String nativeCreateBufferURLWithDirectBuffer(long j16, ByteBuffer byteBuffer);

    private static native String nativeCreateBufferURLWithLegacyArrayBuffer(long j16, byte[] bArr, int i16);

    private static native void nativeDestroy(long j16);

    private static native ByteBuffer nativeGetBuffer(long j16, String str);

    private static native void nativeRevokeBufferURL(long j16, String str);

    public void a(long j16, long j17) {
        h.a("BufferURLManager", "BufferURLManager %d %d %d", Long.valueOf(this.f51287a), Long.valueOf(j16), Long.valueOf(j17));
        nativeBindTo(this.f51287a, j16, j17);
    }

    public void b() {
        h.a("BufferURLManager", "BufferURLManager destroying %d", Long.valueOf(this.f51287a));
        nativeDestroy(this.f51287a);
        this.f51287a = 0L;
        synchronized (this.f51288b) {
            this.f51288b.clear();
        }
        h.a("BufferURLManager", "BufferURLManager destroyed %d", Long.valueOf(this.f51287a));
    }

    public ByteBuffer c(String str) {
        if (str != null) {
            return nativeGetBuffer(this.f51287a, str);
        }
        h.f221830a.e("BufferURLManager", "BufferURLManager getBuffer but url is null", new Object[0]);
        return null;
    }

    public void onJSRevoked(String str) {
        LinkedList linkedList;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.f51288b) {
            linkedList = new LinkedList(this.f51288b);
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(str);
        }
    }
}
