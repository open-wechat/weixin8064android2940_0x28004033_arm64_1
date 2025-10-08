package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64787d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64788e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64789f;

    public r(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64787d = j16;
        this.f64788e = memInfoArr;
        this.f64789f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 3min sum pss > " + this.f64787d, new Object[0]);
        k0.a(k0.f64765a, this.f64788e, 21, this.f64789f, k0.f64767c);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
