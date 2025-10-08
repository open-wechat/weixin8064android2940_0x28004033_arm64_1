package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.ball.model.BallInfo;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
final class y2 implements com.tencent.mm.ipcinvoker.k0 {
    private y2() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        boolean z16;
        s sVarE0 = s.E0();
        int i16 = ((IPCInteger) obj).f64404d;
        List list = sVarE0.f87802a;
        if (ji1.w.a(list)) {
            Iterator it = ((CopyOnWriteArrayList) list).iterator();
            while (it.hasNext()) {
                BallInfo ballInfo = (BallInfo) it.next();
                if (ballInfo.f87634d == i16 && !ballInfo.f87633J) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        return new IPCBoolean(z16);
    }
}
