package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
final class d3 implements com.tencent.mm.ipcinvoker.j {
    private d3() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        s.E0().j0((BallInfo) obj);
        rVar.a(IPCVoid.f64407d);
    }
}
