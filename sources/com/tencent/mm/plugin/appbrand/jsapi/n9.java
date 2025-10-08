package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n9 implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ boolean f77509a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f77510b;

    /* renamed from: c */
    public final /* synthetic */ int f77511c;

    /* renamed from: d */
    public final /* synthetic */ o9 f77512d;

    public n9(o9 o9Var, boolean z16, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f77512d = o9Var;
        this.f77509a = z16;
        this.f77510b = t8Var;
        this.f77511c = i16;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) throws JSONException {
        String stringExtra;
        String stringExtra2;
        JSONArray jSONArray;
        JSONObject jSONObject;
        if (intent != null) {
            stringExtra2 = intent.getStringExtra("key_app_authorize_state");
            stringExtra = intent.getStringExtra("key_app_subscriptions_setting");
        } else {
            stringExtra = "";
            stringExtra2 = stringExtra;
        }
        try {
            jSONArray = new JSONArray(stringExtra2);
        } catch (JSONException unused) {
            jSONArray = new JSONArray();
        }
        boolean z16 = this.f77509a;
        if (z16) {
            try {
                jSONObject = new JSONObject(stringExtra);
            } catch (JSONException unused2) {
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errMsg", this.f77512d.k() + ":ok");
            jSONObject2.put("authSetting", jSONArray);
            if (z16) {
                jSONObject2.put("subscriptionsSetting", jSONObject);
            }
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiOpenSetting", "set json error!", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenSetting", e16, "", new Object[0]);
        }
        this.f77510b.a(this.f77511c, jSONObject2.toString());
    }
}
