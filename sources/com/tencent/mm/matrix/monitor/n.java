package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64777e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64778f;

    public n(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64776d = j16;
        this.f64777e = memInfoArr;
        this.f64778f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum debug-pss > " + this.f64776d, new Object[0]);
        k0.a(k0.f64765a, this.f64777e, 26, this.f64778f, k0.f64766b);
    }
}
