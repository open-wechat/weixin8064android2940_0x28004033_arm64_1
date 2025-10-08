package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64748e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64749f;

    public f0(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64747d = j16;
        this.f64748e = memInfoArr;
        this.f64749f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppStagedBackground 3min sum pss > " + this.f64747d, new Object[0]);
        k0.a(k0.f64765a, this.f64748e, 3, this.f64749f, k0.f64767c);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 10L);
    }
}
