package com.tencent.mm.plugin.appbrand.jsapi.picker;

import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class k0 extends k {

    /* renamed from: m */
    public int f77861m = -1;

    /* renamed from: n */
    public int f77862n = -1;

    /* renamed from: o */
    public int f77863o = Integer.MAX_VALUE;

    /* renamed from: p */
    public int f77864p = Integer.MAX_VALUE;

    /* renamed from: q */
    public int f77865q = -1;

    /* renamed from: r */
    public int f77866r = -1;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.k
    public void e(JSONObject jSONObject) {
        super.e(jSONObject);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.k
    public void f(JSONObject jSONObject) throws NumberFormatException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("range");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("start");
            String strOptString2 = jSONObjectOptJSONObject.optString("end");
            int[] iArrA = ke1.c0.a(strOptString);
            if (iArrA != null) {
                this.f77861m = iArrA[0];
                this.f77862n = iArrA[1];
            }
            int[] iArrA2 = ke1.c0.a(strOptString2);
            if (iArrA2 != null) {
                this.f77863o = iArrA2[0];
                this.f77864p = iArrA2[1];
            }
        }
        this.f77861m = Math.max(this.f77861m, 0);
        this.f77862n = Math.max(this.f77862n, 0);
        this.f77863o = Math.min(this.f77863o, 23);
        this.f77864p = Math.min(this.f77864p, 59);
        int[] iArrA3 = ke1.c0.a(jSONObject.optString("current"));
        if (iArrA3 != null) {
            this.f77865q = iArrA3[0];
            this.f77866r = iArrA3[1];
        }
        h(new i0(this));
    }
}
