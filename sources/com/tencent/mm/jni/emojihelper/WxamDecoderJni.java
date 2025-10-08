package com.tencent.mm.jni.emojihelper;

import android.graphics.Bitmap;
import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class WxamDecoderJni {

    /* renamed from: a, reason: collision with root package name */
    public long f64477a = -1;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("emojihelper");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/jni/emojihelper/WxamDecoderJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/jni/emojihelper/WxamDecoderJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private native long nCreate(byte[] bArr, int i16);

    private native long nCreateWithCache(byte[] bArr, int i16, String str, boolean z16);

    private native int nDecodeNextFrame(long j16);

    private native int nGetFrame(long j16, Bitmap bitmap);

    private native int nGetFrameContentLoop(long j16);

    private native int nGetFrameCount(long j16);

    private native int nGetFrameNextDuration(long j16);

    private native int nGetFrameTime(long j16);

    private native int nGetHeight(long j16);

    private native int nGetWidth(long j16);

    private native int nIsWxGf(long j16);

    private native int nRelease(long j16);

    private native int nRewindBuffer(long j16);

    public Boolean a(byte[] bArr, int i16) {
        long jNCreate = nCreate(bArr, i16);
        this.f64477a = jNCreate;
        return Boolean.valueOf(jNCreate >= 0);
    }

    public Boolean b(byte[] bArr, int i16, String str, boolean z16) {
        long jNCreateWithCache = nCreateWithCache(bArr, i16, str, z16);
        this.f64477a = jNCreateWithCache;
        return Boolean.valueOf(jNCreateWithCache >= 0);
    }

    public int c() {
        return nDecodeNextFrame(this.f64477a);
    }

    public int d(Bitmap bitmap) {
        return nGetFrame(this.f64477a, bitmap);
    }

    public int e() {
        return nGetFrameCount(this.f64477a);
    }

    public int f() {
        return nGetFrameTime(this.f64477a);
    }

    public int g() {
        return nGetHeight(this.f64477a);
    }

    public int h() {
        return nGetWidth(this.f64477a);
    }

    public int i() {
        return nRelease(this.f64477a);
    }
}
