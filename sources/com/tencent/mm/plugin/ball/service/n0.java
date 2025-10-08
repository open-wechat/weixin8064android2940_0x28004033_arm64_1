package com.tencent.mm.plugin.ball.service;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class n0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ zh1.g0 f87788d;

    public n0(i4 i4Var, zh1.g0 g0Var) {
        this.f87788d = g0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        List list;
        FloatBallServiceProxy$BallInfoListParcel floatBallServiceProxy$BallInfoListParcel = (FloatBallServiceProxy$BallInfoListParcel) obj;
        zh1.g0 g0Var = this.f87788d;
        if (floatBallServiceProxy$BallInfoListParcel == null || (list = floatBallServiceProxy$BallInfoListParcel.f87689d) == null || list.isEmpty()) {
            if (g0Var != null) {
                g0Var.a(new ArrayList());
            }
        } else if (g0Var != null) {
            g0Var.a(list);
        }
    }
}
