package com.tencent.mm.plugin.finder.live.widget;

import org.json.JSONException;
import org.json.JSONObject;
import wq4.cz3;

/* loaded from: classes.dex */
public final class s4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a5 f113117a;

    public s4(a5 a5Var) {
        this.f113117a = a5Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws JSONException {
        a5 a5Var = this.f113117a;
        boolean z17 = !a5Var.f111221n.getBoolean(0);
        if (a5Var.f111218h == 1) {
            int i16 = z17 ? 2 : 3;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 11);
            jSONObject.put("sub_element", 1);
            jSONObject.put("sub_type", i16);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 37L, jSONObject.toString(), null, 4, null);
        } else {
            int i17 = z17 ? 2 : 3;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 15);
            jSONObject2.put("sub_element", 1);
            jSONObject2.put("sub_type", i17);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC2, yc2.i4.f434030x1, jSONObject2.toString(), null, 4, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", "auto_gen_live_replay changed to: " + z17, null);
        a5Var.f111221n.set(0, Boolean.valueOf(z17));
        if (a5Var.f111221n.getBoolean(0)) {
            cz3 cz3Var = a5Var.f111221n;
            Boolean bool = Boolean.TRUE;
            cz3Var.set(2, bool);
            if (a5Var.f111221n.getBoolean(3)) {
                a5Var.f111221n.set(1, bool);
            }
        } else {
            cz3 cz3Var2 = a5Var.f111221n;
            Boolean bool2 = Boolean.FALSE;
            cz3Var2.set(2, bool2);
            if (a5Var.f111221n.getBoolean(3)) {
                a5Var.f111221n.set(1, bool2);
            }
        }
        a5.w(a5Var);
    }
}
