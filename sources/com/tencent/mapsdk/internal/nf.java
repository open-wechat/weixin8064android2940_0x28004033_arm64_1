package com.tencent.mapsdk.internal;

import android.os.SystemClock;
import android.util.Log;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.la;

/* loaded from: classes11.dex */
public final class nf extends Thread {

    /* renamed from: c, reason: collision with root package name */
    private static final int f31997c = 80;

    /* renamed from: d, reason: collision with root package name */
    private ne f32000d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f32001e = false;

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f31998a = false;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f31999b = false;

    public nf(ne neVar) {
        setName("tms-texture");
        this.f32000d = neVar;
        LogUtil.a(a()).c(la.a.f31704g, "tms-texture thread create");
    }

    private void d() {
        LogUtil.a(a()).c(la.a.f31704g, "tms-texture thread resume");
        this.f31998a = false;
        synchronized (this) {
            notifyAll();
        }
    }

    private boolean e() {
        tk tkVar;
        ne neVar = this.f32000d;
        if (neVar == null || (tkVar = neVar.f31947i) == null || tkVar.f33082e == 0) {
            return false;
        }
        if (SystemClock.elapsedRealtime() - tkVar.f33089l > 560) {
            tkVar.f33081d.nativeClearDownloadURLCache(tkVar.f33082e);
            tkVar.f33089l = SystemClock.elapsedRealtime();
        }
        return tkVar.f33081d.nativeGenerateTextures(tkVar.f33082e);
    }

    private boolean f() {
        return this.f31999b;
    }

    public final int a() {
        ne neVar = this.f32000d;
        if (neVar != null) {
            return neVar.N;
        }
        return -1;
    }

    public final void b() {
        LogUtil.a(a()).c(la.a.f31704g, "tms-texture thread stop");
        this.f31998a = false;
        this.f32001e = true;
        synchronized (this) {
            notifyAll();
        }
    }

    public final void c() {
        LogUtil.a(a()).b(la.a.f31704g, "tms-texture thread pause");
        this.f31998a = true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ne neVar;
        tk tkVar;
        LogUtil.a(a()).c(la.a.f31704g, "tms-texture thread run");
        while (!this.f32001e) {
            boolean zNativeGenerateTextures = false;
            if (!this.f31998a && (neVar = this.f32000d) != null && (tkVar = neVar.f31947i) != null && tkVar.f33082e != 0) {
                if (SystemClock.elapsedRealtime() - tkVar.f33089l > 560) {
                    tkVar.f33081d.nativeClearDownloadURLCache(tkVar.f33082e);
                    tkVar.f33089l = SystemClock.elapsedRealtime();
                }
                zNativeGenerateTextures = tkVar.f33081d.nativeGenerateTextures(tkVar.f33082e);
            }
            if (!zNativeGenerateTextures) {
                try {
                    synchronized (this) {
                        wait(80L);
                    }
                } catch (InterruptedException e16) {
                    LogUtil.b(Log.getStackTraceString(e16));
                    Thread.currentThread().interrupt();
                }
            }
        }
        this.f31999b = true;
        LogUtil.a(a()).c(la.a.f31704g, "tms-texture thread destroy");
    }
}
