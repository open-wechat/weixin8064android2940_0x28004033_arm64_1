package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MemInfo f64786d;

    public q0(MemInfo memInfo) {
        this.f64786d = memInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.ProcBackgroundMemory", "ProcessDeepBackgroundOwner 3min mem over threshold", new Object[0]);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 2L);
        e1.a(e1.f64740a, this.f64786d, 10, e1.f64741b);
    }
}
