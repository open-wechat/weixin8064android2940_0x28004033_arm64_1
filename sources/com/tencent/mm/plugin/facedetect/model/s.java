package com.tencent.mm.plugin.facedetect.model;

import android.app.ActivityManager;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;

/* loaded from: classes11.dex */
public class s extends com.tencent.mm.memory.a {

    /* renamed from: d, reason: collision with root package name */
    public static final s f94498d = new s();

    /* renamed from: e, reason: collision with root package name */
    public static int f94499e = 0;

    public static void o(int i16, int i17, int i18) {
        m2.j("MicroMsg.FaceByteArrayPool", "preloadCameraData, width: %s, height: %s, count: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i19 = 0; i19 < i18; i19++) {
            byte[] bArr = new byte[((i16 * i17) * 3) / 2];
            s sVar = f94498d;
            synchronized (sVar) {
                sVar.k(bArr);
            }
        }
        m2.j("MicroMsg.FaceByteArrayPool", "preloadCameraData used %sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    @Override // com.tencent.mm.memory.g
    public Object b(Comparable comparable) {
        return new byte[((Integer) comparable).intValue()];
    }

    @Override // com.tencent.mm.memory.g
    public void c() {
        super.c();
    }

    @Override // com.tencent.mm.memory.g
    public long e(Object obj) {
        return ((byte[]) obj).length;
    }

    @Override // com.tencent.mm.memory.g
    public Comparable f(Object obj) {
        byte[] bArr = (byte[]) obj;
        if (bArr == null || bArr.length <= 0) {
            return 0;
        }
        return Integer.valueOf(bArr.length);
    }

    @Override // com.tencent.mm.memory.g
    public long g() {
        return 20971520L;
    }

    @Override // com.tencent.mm.memory.g
    public long h() {
        if (f94499e <= 0) {
            f94499e = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        }
        return f94499e >= 512 ? 20971520L : 10485760L;
    }

    @Override // com.tencent.mm.memory.g
    public Comparable i(Comparable comparable) {
        return (Integer) comparable;
    }

    @Override // com.tencent.mm.memory.g
    public com.tencent.mm.memory.d j(Comparable comparable) {
        return new com.tencent.mm.memory.h(((Integer) comparable).intValue());
    }

    @Override // com.tencent.mm.memory.a
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public synchronized byte[] m(Integer num) {
        byte[] bArr;
        bArr = (byte[]) super.m(num);
        if (bArr == null) {
            bArr = new byte[num.intValue()];
        }
        return bArr;
    }
}
