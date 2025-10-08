package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
final class x2 implements com.tencent.mm.ipcinvoker.j {
    private x2() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        BallInfo ballInfo = (BallInfo) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallServiceProxy", "InitCustomViewInMMProcessTask invoke", null);
        s.E0().y0(ballInfo, new w2(this, rVar, ballInfo));
    }
}
