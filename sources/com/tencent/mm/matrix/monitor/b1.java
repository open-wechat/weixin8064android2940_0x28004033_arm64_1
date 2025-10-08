package com.tencent.mm.matrix.monitor;

import com.tencent.matrix.util.MemInfo;

/* loaded from: classes11.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MemInfo f64727d;

    public b1(MemInfo memInfo) {
        this.f64727d = memInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vi.j.b("MicroMsg.monitor.ProcBackgroundMemory", "ProcessStagedBackgroundOwner 3min mem over threshold", new Object[0]);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1832L, 1L);
        e1.a(e1.f64740a, this.f64727d, 13, e1.f64743d);
    }
}
