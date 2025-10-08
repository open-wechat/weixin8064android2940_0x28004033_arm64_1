package com.tencent.mm.plugin.voip.model;

import wq4.op6;

/* loaded from: classes13.dex */
public final class m implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ n f166695a;

    /* renamed from: b */
    public final /* synthetic */ op6 f166696b;

    public m(n nVar, op6 op6Var) {
        this.f166695a = nVar;
        this.f166696b = op6Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        n nVar = this.f166695a;
        bd4.z0.c(nVar.f166703d, false, false, false, 3, null);
        n.u(nVar, 2);
        nVar.C();
        if (!nVar.n(false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "click accept, directly accept", null);
            nVar.h(this.f166696b);
            nVar.B();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "click accept, hangup and waiting for accept", null);
            nVar.f166713q = true;
            nVar.f166711o = false;
            nVar.f166712p = !nVar.d(false);
            nVar.s();
        }
    }
}
