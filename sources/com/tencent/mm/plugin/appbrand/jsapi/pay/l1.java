package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l1 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77754a;

    /* renamed from: b */
    public final /* synthetic */ int f77755b;

    /* renamed from: c */
    public final /* synthetic */ m1 f77756c;

    public l1(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, m1 m1Var) {
        this.f77754a = c0Var;
        this.f77755b = i16;
        this.f77756c = m1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        RequestMedicalInsurancePayResult requestMedicalInsurancePayResult = (RequestMedicalInsurancePayResult) appBrandProxyUIProcessTask$ProcessResult;
        m1 m1Var = this.f77756c;
        int i16 = this.f77755b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77754a;
        if (requestMedicalInsurancePayResult == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRequestMedicalInsurancePay", "onReceiveResult get NULL result", null);
            m1Var.getClass();
            str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, m1Var.u(str, jSONObject));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestMedicalInsurancePay", "onReceiveResult result:" + requestMedicalInsurancePayResult.f77684d + " data:" + requestMedicalInsurancePayResult.f77685e, null);
        if (kotlin.jvm.internal.o.b(requestMedicalInsurancePayResult.f77684d, oa.b.SUCCESS)) {
            JSONObject jSONObject2 = requestMedicalInsurancePayResult.f77685e;
            m1Var.getClass();
            String str4 = TextUtils.isEmpty(null) ? "ok" : null;
            str = str4 != null ? str4 : "";
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, m1Var.u(str, jSONObject2));
            return;
        }
        JSONObject jSONObject3 = requestMedicalInsurancePayResult.f77685e;
        if (jSONObject3 != null) {
            String str6 = requestMedicalInsurancePayResult.f77684d;
            m1Var.getClass();
            str2 = TextUtils.isEmpty(str6) ? "fail:internal error" : str6;
            str = str2 != null ? str2 : "";
            String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            c0Var.a(i16, m1Var.u(str, jSONObject3));
            return;
        }
        String str8 = requestMedicalInsurancePayResult.f77684d;
        m1Var.getClass();
        str2 = TextUtils.isEmpty(str8) ? "fail:internal error" : str8;
        str = str2 != null ? str2 : "";
        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 4);
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        c0Var.a(i16, m1Var.u(str, jSONObject4));
    }
}
