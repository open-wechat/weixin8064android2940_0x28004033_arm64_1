package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64754f;

    public h(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64752d = j16;
        this.f64753e = memInfoArr;
        this.f64754f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64752d, new Object[0]);
        k0.a(k0.f64765a, this.f64753e, 18, this.f64754f, k0.f64766b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
