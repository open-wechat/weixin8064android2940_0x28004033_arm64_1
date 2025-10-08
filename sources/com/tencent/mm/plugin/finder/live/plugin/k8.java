package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k8 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ o8 f107139a;

    public k8(o8 o8Var) {
        this.f107139a = o8Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (this.f107139a.s1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.i4 i4Var = yc2.i4.f434015q1;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "3");
            pp2.qa.L6(qaVar, i4Var, jSONObject.toString(), null, 4, null);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa qaVar2 = (pp2.qa) mVarC2;
        yc2.a1 a1Var = yc2.a1.f433727e;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "1");
        pp2.qa.wf(qaVar2, 34L, jSONObject2.toString(), null, 4, null);
    }
}
