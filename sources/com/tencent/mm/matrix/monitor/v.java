package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64800e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64801f;

    public v(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64799d = j16;
        this.f64800e = memInfoArr;
        this.f64801f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 3min sum pss > " + this.f64799d, new Object[0]);
        k0.a(k0.f64765a, this.f64800e, 8, this.f64801f, k0.f64767c);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
