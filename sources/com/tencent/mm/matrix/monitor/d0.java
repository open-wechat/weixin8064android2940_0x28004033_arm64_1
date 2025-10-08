package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64735e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64736f;

    public d0(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64734d = j16;
        this.f64735e = memInfoArr;
        this.f64736f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppStagedBackground 1min sum pss > " + this.f64734d, new Object[0]);
        k0.a(k0.f64765a, this.f64735e, 11, this.f64736f, k0.f64766b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 10L);
    }
}
