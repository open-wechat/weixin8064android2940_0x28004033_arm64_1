package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64795f;

    public t(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64793d = j16;
        this.f64794e = memInfoArr;
        this.f64795f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 3min sum pss > " + this.f64793d, new Object[0]);
        k0.a(k0.f64765a, this.f64794e, 20, this.f64795f, k0.f64767c);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
