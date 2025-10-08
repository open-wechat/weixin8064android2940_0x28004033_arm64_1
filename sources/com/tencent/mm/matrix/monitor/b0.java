package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64726f;

    public b0(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64724d = j16;
        this.f64725e = memInfoArr;
        this.f64726f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum pss > " + this.f64724d, new Object[0]);
        k0.a(k0.f64765a, this.f64725e, 16, this.f64726f, k0.f64768d);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 11L);
    }
}
