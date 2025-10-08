package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f78860a;

    /* renamed from: b */
    public final /* synthetic */ int f78861b;

    /* renamed from: c */
    public final /* synthetic */ y f78862c;

    public x(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, y yVar) {
        this.f78860a = c0Var;
        this.f78861b = i16;
        this.f78862c = yVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        ShowWCCoinFirstBuyCoinTipsResult showWCCoinFirstBuyCoinTipsResult = (ShowWCCoinFirstBuyCoinTipsResult) appBrandProxyUIProcessTask$ProcessResult;
        y yVar = this.f78862c;
        int i16 = this.f78861b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f78860a;
        if (showWCCoinFirstBuyCoinTipsResult == null) {
            m2.e("MicroMsg.JsApiShowWCCoinFirstBuyCoinTips", "onReceiveResult get NULL result", null);
            yVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, yVar.u(str2, jSONObject));
            return;
        }
        m2.j("MicroMsg.JsApiShowWCCoinFirstBuyCoinTips", "onReceiveResult resultCode:%s", showWCCoinFirstBuyCoinTipsResult.f78829d);
        if (kotlin.jvm.internal.o.b(showWCCoinFirstBuyCoinTipsResult.f78829d, "ok")) {
            yVar.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, yVar.u(str2, jSONObject2));
            return;
        }
        String str5 = "fail " + showWCCoinFirstBuyCoinTipsResult.f78829d;
        yVar.getClass();
        str = TextUtils.isEmpty(str5) ? null : str5;
        str2 = str != null ? str : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        c0Var.a(i16, yVar.u(str2, jSONObject3));
    }
}
