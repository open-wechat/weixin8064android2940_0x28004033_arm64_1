package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCVoid;

/* loaded from: classes13.dex */
final class e4 implements com.tencent.mm.ipcinvoker.j {
    private e4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        FloatBallServiceProxy$UpdateBallVisibilityParcel floatBallServiceProxy$UpdateBallVisibilityParcel = (FloatBallServiceProxy$UpdateBallVisibilityParcel) obj;
        s.E0().J(floatBallServiceProxy$UpdateBallVisibilityParcel.f87703e, floatBallServiceProxy$UpdateBallVisibilityParcel.f87702d);
        rVar.a(IPCVoid.f64407d);
    }
}
