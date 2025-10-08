package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64762f;

    public j(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64760d = j16;
        this.f64761e = memInfoArr;
        this.f64762f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64760d, new Object[0]);
        k0.a(k0.f64765a, this.f64761e, 17, this.f64762f, k0.f64766b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
