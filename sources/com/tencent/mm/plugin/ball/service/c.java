package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
public class c implements com.tencent.mm.plugin.ball.ui.v0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f87717a;

    public c(d dVar) {
        this.f87717a = dVar;
    }

    @Override // com.tencent.mm.plugin.ball.ui.v0
    public void a(int i16, int i17) {
        BallInfo ballInfo;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "floatBallProxyUIResultCallback, reach count limit, callback: %d", Integer.valueOf(i17));
        d dVar = this.f87717a;
        if (i17 != 1) {
            if (i17 == 2 && i16 == 1 && (ballInfo = dVar.f87720d) != null) {
                ballInfo.M.f87678n = 2;
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().h(dVar.f87720d);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "floatBallProxyUIResultCallback, show float menu view", null);
        zh1.x xVar = dVar.f87724h;
        if (xVar != null) {
            xVar.z0();
            if (dVar.q1()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "doContinueAddFloatBall add new after remove floatBall done", null);
                dVar.A1().f87678n = 1;
                dVar.H1(true, 7);
            } else if (dVar.f87720d != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallHelper", "doContinueAddFloatBall onReceiveResult not add, canAdd", null);
                dVar.A1().f87678n = 2;
                ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().h(dVar.f87720d);
            }
        }
    }
}
