package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
final class f4 implements com.tencent.mm.ipcinvoker.j {
    private f4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallServiceProxy", "UpdateCustomViewInMMProcessTask invoke", null);
        s.E0().W((BallInfo) obj);
    }
}
