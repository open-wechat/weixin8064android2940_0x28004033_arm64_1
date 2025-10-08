package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64807f;

    public x(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64805d = j16;
        this.f64806e = memInfoArr;
        this.f64807f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64805d, new Object[0]);
        k0.a(k0.f64765a, this.f64806e, 23, this.f64807f, k0.f64768d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
