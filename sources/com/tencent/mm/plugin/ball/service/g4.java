package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes13.dex */
final class g4 implements com.tencent.mm.ipcinvoker.j {
    private g4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        FloatBallServiceProxy$IPCKeyBoardChangedInfo floatBallServiceProxy$IPCKeyBoardChangedInfo = (FloatBallServiceProxy$IPCKeyBoardChangedInfo) obj;
        s.E0().n(floatBallServiceProxy$IPCKeyBoardChangedInfo.f87696d, floatBallServiceProxy$IPCKeyBoardChangedInfo.f87697e, floatBallServiceProxy$IPCKeyBoardChangedInfo.f87698f, floatBallServiceProxy$IPCKeyBoardChangedInfo.f87699g);
        rVar.a(IPCVoid.f64407d);
    }
}
