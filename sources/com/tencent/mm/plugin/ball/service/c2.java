package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes6.dex */
final class c2 implements com.tencent.mm.ipcinvoker.k0 {
    private c2() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        return new IPCBoolean(s.E0().f0((BallInfo) obj));
    }
}
