package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f108379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v5 f108380e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(JSONObject jSONObject, v5 v5Var) {
        super(0);
        this.f108379d = jSONObject;
        this.f108380e = v5Var;
    }

    @Override // di5.a
    public Object invoke() {
        JSONObject jSONObjectOptJSONObject = this.f108379d.optJSONObject("params");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("beforeLiveToast", "") : null;
        if (!(strOptString == null || strOptString.length() == 0)) {
            v5 v5Var = this.f108380e;
            tw4.u7.m(v5Var.f3734d.getContext(), strOptString);
            com.tencent.mm.sdk.platformtools.m2.j(v5Var.f108639q, "toastMsg: " + strOptString, null);
        }
        return oh5.f0.f319900a;
    }
}
