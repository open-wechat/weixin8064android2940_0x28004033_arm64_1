package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c80 extends s65.n0 {
    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        qb2.nc ncVar = qb2.nc.f334681a;
        if (qb2.nc.f334689e) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.i4 i4Var = yc2.i4.f434015q1;
            JSONObject jSONObject = new JSONObject();
            yc2.c1[] c1VarArr = yc2.c1.f433768d;
            jSONObject.put("type", "1");
            pp2.qa.L6((pp2.qa) mVarC, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC2;
        yc2.q3 q3Var = yc2.q3.f434386u1;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "1");
        yc2.p0.Ma(p0Var, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
