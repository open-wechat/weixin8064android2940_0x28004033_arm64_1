package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ c0 f77711a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77712b;

    /* renamed from: c */
    public final /* synthetic */ int f77713c;

    public b0(c0 c0Var, com.tencent.mm.plugin.appbrand.service.c0 c0Var2, int i16) {
        this.f77711a = c0Var;
        this.f77712b = c0Var2;
        this.f77713c = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        af0.c.b("MicroMsg.JsApiOpenHKOfflinePay", "on result, requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        c0 c0Var = this.f77711a;
        if (c0Var.f77714g != i16) {
            return true;
        }
        int i18 = this.f77713c;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = this.f77712b;
        if (i17 == -1001) {
            af0.c.b("MicroMsg.JsApiOpenHKOfflinePay", "check pay jspi fail\uff1auser wallet region is not hk", new Object[0]);
            c0Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:require user interaction" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 7);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var2.a(i18, c0Var.u(str2, jSONObject));
            return true;
        }
        if (i17 != -1) {
            af0.c.b("MicroMsg.JsApiOpenHKOfflinePay", "check pay jspi fail", new Object[0]);
            c0Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var2.a(i18, c0Var.u(str2, jSONObject2));
            return true;
        }
        af0.c.b("MicroMsg.JsApiOpenHKOfflinePay", "goto hkoffline pay finish", new Object[0]);
        c0Var.getClass();
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        c0Var2.a(i18, c0Var.u(str2, jSONObject3));
        return true;
    }
}
