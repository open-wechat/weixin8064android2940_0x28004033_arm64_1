package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
final class y3 implements com.tencent.mm.ipcinvoker.j {
    private y3() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        com.tencent.mm.sdk.platformtools.x3.h(new x3(this, (BallInfo) obj));
        rVar.a(IPCVoid.f64407d);
    }
}
