package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class v0 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ sf2.s2 f110321a;

    public v0(sf2.s2 s2Var) {
        this.f110321a = s2Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            HashMap map = new HashMap();
            map.put("liveid", ah0.v.t(this.f110321a.f355588m.getLong(0)));
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.r1 r1Var = yc2.r1.K2;
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            if (strC == null) {
                strC = "";
            }
            yc2.m1 m1Var = yc2.m1.f434097d;
            pp2.qa.w4(qaVar, r1Var, map, strC, "temp_30", null, null, false, 112, null);
        }
    }
}
