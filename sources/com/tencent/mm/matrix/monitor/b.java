package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64723f;

    public b(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64721d = j16;
        this.f64722e = memInfoArr;
        this.f64723f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64721d, new Object[0]);
        k0.a(k0.f64765a, this.f64722e, 24, this.f64723f, k0.f64768d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
