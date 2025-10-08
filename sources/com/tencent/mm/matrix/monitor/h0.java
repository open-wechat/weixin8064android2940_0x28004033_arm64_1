package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64757f;

    public h0(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64755d = j16;
        this.f64756e = memInfoArr;
        this.f64757f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppStagedBackground 3min sum pss > " + this.f64755d, new Object[0]);
        k0.a(k0.f64765a, this.f64756e, 15, this.f64757f, k0.f64768d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 10L);
    }
}
