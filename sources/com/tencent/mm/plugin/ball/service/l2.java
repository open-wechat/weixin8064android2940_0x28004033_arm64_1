package com.tencent.mm.plugin.ball.service;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
final class l2 implements com.tencent.mm.ipcinvoker.j {
    private l2() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        List list = s.E0().f87802a;
        if (ji1.w.a(list)) {
            ArrayList arrayList = new ArrayList(list);
            if (rVar != null) {
                rVar.a(new FloatBallServiceProxy$BallInfoListParcel(arrayList));
                return;
            }
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        if (rVar != null) {
            rVar.a(new FloatBallServiceProxy$BallInfoListParcel(arrayList2));
        }
    }
}
