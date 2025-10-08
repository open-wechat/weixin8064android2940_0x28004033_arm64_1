package com.tencent.mm.plugin.finder.live.widget;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a5 f113506a;

    public w4(a5 a5Var) {
        this.f113506a = a5Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws JSONException {
        int i16;
        a5 a5Var = this.f113506a;
        boolean z17 = !a5Var.f111221n.getBoolean(1);
        if (a5Var.f111218h == 1) {
            i16 = z17 ? 2 : 3;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 11);
            jSONObject.put("sub_element", 2);
            jSONObject.put("sub_type", i16);
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf((pp2.qa) mVarC, 37L, jSONObject.toString(), null, 4, null);
        } else {
            i16 = z17 ? 2 : 3;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("element", 15);
            jSONObject2.put("sub_element", 2);
            jSONObject2.put("sub_type", i16);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC2, yc2.i4.f434030x1, jSONObject2.toString(), null, 4, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", "intelligently_gen_replay_highlight changed to: " + z17, null);
        a5Var.f111221n.set(1, Boolean.valueOf(z17));
    }
}
