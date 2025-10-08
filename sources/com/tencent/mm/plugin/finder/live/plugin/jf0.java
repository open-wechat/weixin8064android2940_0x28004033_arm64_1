package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class jf0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f107079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lf0 f107080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf0(JSONObject jSONObject, lf0 lf0Var) {
        super(0);
        this.f107079d = jSONObject;
        this.f107080e = lf0Var;
    }

    @Override // di5.a
    public Object invoke() {
        JSONObject jSONObjectOptJSONObject = this.f107079d.optJSONObject("params");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("beforeLiveToast", "") : null;
        if (!(strOptString == null || strOptString.length() == 0)) {
            lf0 lf0Var = this.f107080e;
            tw4.u7.m(lf0Var.f3734d.getContext(), strOptString);
            com.tencent.mm.sdk.platformtools.m2.j(lf0Var.f107318q, "toastMsg: " + strOptString, null);
        }
        return oh5.f0.f319900a;
    }
}
