package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class n1 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77770a;

    /* renamed from: b */
    public final /* synthetic */ int f77771b;

    /* renamed from: c */
    public final /* synthetic */ o1 f77772c;

    public n1(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, o1 o1Var) {
        this.f77770a = c0Var;
        this.f77771b = i16;
        this.f77772c = o1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        RequestMerchantTransferResult requestMerchantTransferResult = (RequestMerchantTransferResult) appBrandProxyUIProcessTask$ProcessResult;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestMerchantTransfer", "onReceiveResult result:" + requestMerchantTransferResult.f77695d + " data:" + requestMerchantTransferResult.f77696e, null);
        boolean zB = kotlin.jvm.internal.o.b(requestMerchantTransferResult.f77695d, oa.b.SUCCESS);
        o1 o1Var = this.f77772c;
        int i16 = this.f77771b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77770a;
        if (zB) {
            JSONObject jSONObject = requestMerchantTransferResult.f77696e;
            o1Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, o1Var.u(str2, jSONObject));
            return;
        }
        JSONObject jSONObject2 = requestMerchantTransferResult.f77696e;
        if (jSONObject2 != null) {
            o1Var.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, o1Var.u(str2, jSONObject2));
            return;
        }
        o1Var.getClass();
        str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str2 = str != null ? str : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 4);
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        c0Var.a(i16, o1Var.u(str2, jSONObject3));
    }
}
