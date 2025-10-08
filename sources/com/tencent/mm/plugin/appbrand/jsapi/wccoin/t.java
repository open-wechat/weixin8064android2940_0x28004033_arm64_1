package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class t implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f78854a;

    /* renamed from: b */
    public final /* synthetic */ int f78855b;

    /* renamed from: c */
    public final /* synthetic */ u f78856c;

    public t(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, u uVar) {
        this.f78854a = c0Var;
        this.f78855b = i16;
        this.f78856c = uVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        EnterWCCoinHomePageResult enterWCCoinHomePageResult = (EnterWCCoinHomePageResult) appBrandProxyUIProcessTask$ProcessResult;
        u uVar = this.f78856c;
        int i16 = this.f78855b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f78854a;
        if (enterWCCoinHomePageResult == null) {
            m2.e("MicroMsg.JsApiEnterWCCoinHomePage", "onReceiveResult get NULL result", null);
            uVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, uVar.u(str2, jSONObject));
            return;
        }
        m2.j("MicroMsg.JsApiEnterWCCoinHomePage", "onReceiveResult resultCode:%s", enterWCCoinHomePageResult.f78827d);
        if (kotlin.jvm.internal.o.b(enterWCCoinHomePageResult.f78827d, "ok")) {
            uVar.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, uVar.u(str2, jSONObject2));
            return;
        }
        String str5 = "fail " + enterWCCoinHomePageResult.f78827d;
        uVar.getClass();
        str = TextUtils.isEmpty(str5) ? null : str5;
        str2 = str != null ? str : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e18) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
        }
        c0Var.a(i16, uVar.u(str2, jSONObject3));
    }
}
