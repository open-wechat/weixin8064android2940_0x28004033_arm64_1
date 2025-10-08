package com.tencent.mm.plugin.appbrand.jsapi.biz;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k0 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f75491d;

    public k0(JSONObject jSONObject) {
        this.f75491d = jSONObject;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("extraInfoFromWebview", this.f75491d.optString("nativeExtraData", ""));
        return jSONObject.toString();
    }
}
