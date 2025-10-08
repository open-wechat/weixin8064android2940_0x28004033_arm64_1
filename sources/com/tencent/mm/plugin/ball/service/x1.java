package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
final class x1 implements com.tencent.mm.ipcinvoker.j {
    private x1() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        s.E0().k((BallInfo) obj, new w1(this, rVar));
    }
}
