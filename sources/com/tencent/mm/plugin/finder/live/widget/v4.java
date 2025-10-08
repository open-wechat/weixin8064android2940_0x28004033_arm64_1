package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v4 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a5 f113385a;

    public v4(a5 a5Var) {
        this.f113385a = a5Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            if (this.f113385a.f111218h != 1) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("element", 15);
                jSONObject.put("sub_element", 3);
                jSONObject.put("sub_type", 1);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434030x1, jSONObject.toString(), null, 4, null);
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 11);
            jSONObject2.put("sub_element", 3);
            jSONObject2.put("sub_type", 1);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf((pp2.qa) mVarC2, 37L, jSONObject2.toString(), null, 4, null);
        }
    }
}
