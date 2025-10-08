package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
final class y1 implements com.tencent.mm.ipcinvoker.j {
    private y1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        BallInfo ballInfo = (BallInfo) obj;
        if (ballInfo != null) {
            h.a(ballInfo, s.E0().f87802a);
        }
        rVar.a(IPCVoid.f64407d);
    }
}
