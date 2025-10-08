package com.tencent.mm.matrix.monitor;

import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public final class o0 extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        p0.f64784a = true;
        ((rd5.t0) rd5.t0.f344539d).k(n0.f64779d, TimeUnit.SECONDS.toMillis(70L), "MicroMsg.MemoryReportProcRecycleApplier");
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.MemoryReportProcRecycleApplier");
        p0.f64784a = false;
    }
}
