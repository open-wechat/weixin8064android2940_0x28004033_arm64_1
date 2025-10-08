package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class r5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v5 f108059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f108060e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(v5 v5Var, JSONObject jSONObject) {
        super(0);
        this.f108059d = v5Var;
        this.f108060e = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        v5 v5Var = this.f108059d;
        aj0.c.e(v5Var.f108638p, aj0.b.f3815t2, null, 2, null);
        JSONObject jSONObjectOptJSONObject = this.f108060e.optJSONObject("params");
        if (!(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optBoolean("isCancelPromoting", false) : false)) {
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("toastWording", "") : null;
            if (!(strOptString == null || strOptString.length() == 0)) {
                tw4.u7.h(v5Var.f3734d.getContext(), strOptString);
                com.tencent.mm.sdk.platformtools.m2.j(v5Var.f108639q, "toastMsg: " + strOptString, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
