package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class hf0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lf0 f106871d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f106872e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hf0(lf0 lf0Var, JSONObject jSONObject) {
        super(0);
        this.f106871d = lf0Var;
        this.f106872e = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        lf0 lf0Var = this.f106871d;
        aj0.c.e(lf0Var.f107317p, aj0.b.f3830w2, null, 2, null);
        JSONObject jSONObjectOptJSONObject = this.f106872e.optJSONObject("params");
        if (!(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("isCancelPromoting", false) : false)) {
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("toastWording", "") : null;
            if (!(strOptString == null || strOptString.length() == 0)) {
                tw4.u7.h(lf0Var.f3734d.getContext(), strOptString);
                com.tencent.mm.sdk.platformtools.m2.j(lf0Var.f107318q, "toastMsg: " + strOptString, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
