package com.tencent.mm.plugin.ball.service;

import android.os.ResultReceiver;
import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes13.dex */
final class w3 implements com.tencent.mm.ipcinvoker.j {
    private w3() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        s.E0().getClass();
        com.tencent.mm.plugin.ball.ui.q0 q0VarE = com.tencent.mm.plugin.ball.ui.q0.e();
        q0VarE.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.plugin.ball.ui.l0(q0VarE, true, (ResultReceiver) obj));
        rVar.a(IPCVoid.f64407d);
    }
}
