package com.tencent.mm.plugin.finder.live.widget;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a5 f113274a;

    public u4(a5 a5Var) {
        this.f113274a = a5Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws JSONException {
        a5 a5Var = this.f113274a;
        boolean z17 = !a5Var.f111221n.getBoolean(2);
        if (a5Var.f111218h == 1) {
            int i16 = z17 ? 2 : 3;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("element", 11);
            jSONObject.put("sub_element", 3);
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
            jSONObject2.put("sub_element", 3);
            jSONObject2.put("sub_type", i17);
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC2, yc2.i4.f434030x1, jSONObject2.toString(), null, 4, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorLiveReplaySettingWidget", "enable_replay_dump_danmu changed to: " + z17, null);
        a5Var.f111221n.set(2, Boolean.valueOf(z17));
    }
}
