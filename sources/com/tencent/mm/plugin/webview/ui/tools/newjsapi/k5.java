package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k5 implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f176171d;

    public k5(JSONObject jSONObject) {
        this.f176171d = jSONObject;
    }

    @Override // j11.p0
    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("extraInfoFromWebview", this.f176171d.optString("nativeExtraData", ""));
        return jSONObject.toString();
    }
}
