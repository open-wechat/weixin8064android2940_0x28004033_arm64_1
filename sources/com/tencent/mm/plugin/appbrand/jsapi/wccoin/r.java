package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.c1;

/* loaded from: classes.dex */
public final class r implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f78851a;

    /* renamed from: b */
    public final /* synthetic */ int f78852b;

    /* renamed from: c */
    public final /* synthetic */ s f78853c;

    public r(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, s sVar) {
        this.f78851a = c0Var;
        this.f78852b = i16;
        this.f78853c = sVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        String str;
        String str2;
        ConsumeWCCoinResult consumeWCCoinResult = (ConsumeWCCoinResult) appBrandProxyUIProcessTask$ProcessResult;
        s sVar = this.f78853c;
        int i16 = this.f78852b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f78851a;
        if (consumeWCCoinResult == null) {
            m2.e("MicroMsg.JsApiConsumeWCCoin", "onReceiveResult get NULL result", null);
            sVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, sVar.u(str2, jSONObject));
            return;
        }
        m2.j("MicroMsg.JsApiConsumeWCCoin", "onReceiveResult resultCode:%s", consumeWCCoinResult.f78824d);
        if (kotlin.jvm.internal.o.b(consumeWCCoinResult.f78824d, "ok")) {
            HashMap mapH = c1.h(new oh5.l("balance", consumeWCCoinResult.f78825e));
            sVar.getClass();
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            mapH.put("errno", 0);
            c0Var.a(i16, sVar.t("ok", mapH));
            return;
        }
        String str5 = "fail " + consumeWCCoinResult.f78824d;
        sVar.getClass();
        str = TextUtils.isEmpty(str5) ? null : str5;
        str2 = str != null ? str : "";
        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        c0Var.a(i16, sVar.u(str2, jSONObject2));
    }
}
