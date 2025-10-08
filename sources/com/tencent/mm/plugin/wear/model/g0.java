package com.tencent.mm.plugin.wear.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final q3 f171397a;

    public g0() {
        if (eo.h.b(18)) {
            this.f171397a = new f0(this, "WearWorker_worker_thread");
            m2.j("MicroMsg.Wear.WearWorker", "start worker", null);
        }
    }

    public void a(gh4.d dVar) {
        q3 q3Var = this.f171397a;
        if (q3Var != null) {
            q3Var.sendMessage(q3Var.obtainMessage(0, dVar));
        }
    }
}
