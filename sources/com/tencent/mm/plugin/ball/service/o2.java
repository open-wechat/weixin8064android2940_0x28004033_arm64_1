package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.ball.view.FloatBallView;

/* loaded from: classes13.dex */
final class o2 implements com.tencent.mm.ipcinvoker.k0 {
    private o2() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        FloatBallView floatBallView;
        com.tencent.mm.plugin.ball.ui.n nVar = com.tencent.mm.plugin.ball.ui.q0.e().f87929d;
        int currentCollapseState = -1;
        if (nVar == null || (floatBallView = nVar.f87901c) == null) {
            zh1.k[] kVarArr = zh1.k.f444802d;
        } else {
            currentCollapseState = floatBallView.getCurrentCollapseState();
        }
        return new IPCInteger(currentCollapseState);
    }
}
