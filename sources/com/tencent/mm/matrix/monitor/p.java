package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64781d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64782e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64783f;

    public p(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64781d = j16;
        this.f64782e = memInfoArr;
        this.f64783f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64781d, new Object[0]);
        k0.a(k0.f64765a, this.f64782e, 25, this.f64783f, k0.f64768d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
