package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class f2 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77733a;

    /* renamed from: b */
    public final /* synthetic */ int f77734b;

    /* renamed from: c */
    public final /* synthetic */ g2 f77735c;

    public f2(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, g2 g2Var) {
        this.f77733a = c0Var;
        this.f77734b = i16;
        this.f77735c = g2Var;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        if (i16 != 34) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestWCPayRealnameVerify", "result code not equal", null);
            return false;
        }
        g2 g2Var = this.f77735c;
        int i18 = this.f77734b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77733a;
        if (i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestWCPayRealnameVerify", "result ok", null);
            g2Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i18, g2Var.u(str2, jSONObject));
        } else if (i17 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestWCPayRealnameVerify", "result cancel", null);
            g2Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i18, g2Var.u(str2, jSONObject2));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestWCPayRealnameVerify", "result fail", null);
            g2Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            c0Var.a(i18, g2Var.u(str2, jSONObject3));
        }
        return true;
    }
}
