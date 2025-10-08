package com.tencent.mm.plugin.finder.live.widget;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class kb {
    public kb(kotlin.jvm.internal.i iVar) {
    }

    public final void a(int i16, int i17) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("hscreen_switch_status", i17);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.P1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void b(int i16, int i17, int i18) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("barrage_range", i18);
        jSONObject.put("hscreen_switch_status", i17);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.P1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void c(int i16, int i17, int i18) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("transparency_range", i18);
        jSONObject.put("hscreen_switch_status", i17);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.P1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
