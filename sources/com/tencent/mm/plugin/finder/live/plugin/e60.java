package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class e60 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qd2.f0 f106474d;

    public e60(qd2.f0 f0Var) {
        this.f106474d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qb2.nc ncVar = qb2.nc.f334681a;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = qb2.nc.f334687d;
        if (k0Var != null) {
            aj0.b bVar = aj0.b.H2;
            Bundle bundle = new Bundle();
            qx1 qx1Var = new qx1();
            qx1Var.set(0, 7);
            qd2.f0 f0Var = this.f106474d;
            qx1Var.set(2, new com.tencent.mm.protobuf.g(f0Var.f335580v.toByteArray()));
            qx1Var.set(4, Long.valueOf(f0Var.f335623d));
            qx1Var.set(5, f0Var.f335625f);
            bundle.putByteArray("PARAM_FINDER_LIVE_PROMOTE_DATA", qx1Var.toByteArray());
            k0Var.statusChange(bVar, bundle);
        }
    }
}
