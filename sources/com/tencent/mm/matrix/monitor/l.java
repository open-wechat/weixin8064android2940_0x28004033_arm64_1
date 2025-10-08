package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f64771d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MemInfo[] f64772e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f64773f;

    public l(long j16, MemInfo[] memInfoArr, int i16) {
        this.f64771d = j16;
        this.f64772e = memInfoArr;
        this.f64773f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.AppBackgroundMemory", "AppDeepBackground 1min sum ams-pss with isolated xweb pss > " + this.f64771d, new Object[0]);
        k0.a(k0.f64765a, this.f64772e, 27, this.f64773f, k0.f64766b);
    }
}
