package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64744d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64745e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64746f;

    public f(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64744d = j16;
        this.f64745e = memInfoArr;
        this.f64746f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64744d, new Object[0]);
        k0.a(k0.f64765a, this.f64745e, 19, this.f64746f, k0.f64766b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
