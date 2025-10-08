package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MemInfo f64814d;

    public z0(MemInfo memInfo) {
        this.f64814d = memInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.ProcBackgroundMemory", "ProcessStagedBackgroundOwner 3min mem over threshold", new Object[0]);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 1L);
        e1.a(e1.f64740a, this.f64814d, 1, e1.f64742c);
    }
}
