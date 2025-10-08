package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64733f;

    public d(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64731d = j16;
        this.f64732e = memInfoArr;
        this.f64733f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64731d, new Object[0]);
        k0.a(k0.f64765a, this.f64732e, 12, this.f64733f, k0.f64766b);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
