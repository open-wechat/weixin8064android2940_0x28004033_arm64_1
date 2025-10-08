package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class m0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f75492d;

    /* renamed from: e */
    public final /* synthetic */ int f75493e;

    /* renamed from: f */
    public final /* synthetic */ n0 f75494f;

    public m0(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, n0 n0Var) {
        this.f75492d = lVar;
        this.f75493e = i16;
        this.f75494f = n0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        JSONObject jSONObject;
        String str;
        JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet = (JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet) obj;
        try {
            jSONObject = new JSONObject(jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet.f75459f.f64406d);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        boolean z16 = jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet.f75457d;
        n0 n0Var = this.f75494f;
        int i16 = this.f75493e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f75492d;
        if (z16) {
            n0Var.getClass();
            String str2 = TextUtils.isEmpty(null) ? "ok" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            lVar.a(i16, n0Var.u(str, jSONObject));
            return;
        }
        n0Var.getClass();
        String str4 = jsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet.f75458e;
        if (TextUtils.isEmpty(str4)) {
            str4 = "fail:internal error";
        }
        str = str4 != null ? str4 : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        lVar.a(i16, n0Var.u(str, jSONObject));
    }
}
