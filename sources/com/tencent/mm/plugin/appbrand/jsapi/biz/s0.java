package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s0 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75498a;

    /* renamed from: b */
    public final /* synthetic */ int f75499b;

    /* renamed from: c */
    public final /* synthetic */ t0 f75500c;

    public s0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, t0 t0Var) {
        this.f75498a = lVar;
        this.f75499b = i16;
        this.f75500c = t0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        JsApiStartBindPhone$BindPhoneResult jsApiStartBindPhone$BindPhoneResult = (JsApiStartBindPhone$BindPhoneResult) appBrandProxyUIProcessTask$ProcessResult;
        int i16 = jsApiStartBindPhone$BindPhoneResult.f75461d;
        t0 t0Var = this.f75500c;
        int i17 = this.f75499b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75498a;
        if (i16 == 1) {
            m2.j("MicroMsg.JsApiStartBindPhone", "startBindPhone return, already bound", null);
            t0Var.getClass();
            String str = TextUtils.isEmpty("already bound") ? "fail:internal error" : "already bound";
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i17, t0Var.u(str, jSONObject));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("bound", jsApiStartBindPhone$BindPhoneResult.f75462e);
        t0Var.getClass();
        String str3 = TextUtils.isEmpty(null) ? "ok" : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i17, t0Var.u(str3, jSONObject2));
    }
}
