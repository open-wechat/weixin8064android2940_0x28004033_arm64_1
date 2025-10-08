package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes6.dex */
final class d2 implements com.tencent.mm.ipcinvoker.j {
    private d2() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        s sVarE0 = s.E0();
        sVarE0.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallService", "resetReadyStatusBallInfo", null);
        sVarE0.f87809h = null;
        rVar.a(IPCVoid.f64407d);
    }
}
