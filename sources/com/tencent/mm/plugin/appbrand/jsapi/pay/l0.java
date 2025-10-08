package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77751d;

    /* renamed from: e */
    public final /* synthetic */ int f77752e;

    /* renamed from: f */
    public final /* synthetic */ r0 f77753f;

    public l0(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16, r0 r0Var) {
        this.f77751d = c0Var;
        this.f77752e = i16;
        this.f77753f = r0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        JsApiReportCrossPlatformPayResponse jsApiReportCrossPlatformPayResponse = (JsApiReportCrossPlatformPayResponse) obj;
        String str = jsApiReportCrossPlatformPayResponse != null ? jsApiReportCrossPlatformPayResponse.f77681d : null;
        r0 r0Var = this.f77753f;
        int i16 = this.f77752e;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77751d;
        if (str != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiReportCrossPlatformPay", "callback sessionId: ".concat(str), null);
            HashMap map = new HashMap();
            map.put("sessionId", str);
            r0Var.getClass();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            c0Var.a(i16, r0Var.t("ok", map));
            k0 k0Var = new k0();
            k0Var.t(map);
            c0Var.w(k0Var);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiReportCrossPlatformPay", "callback sessionId is null", null);
        r0Var.getClass();
        String str3 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 4);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        c0Var.a(i16, r0Var.u(str3, jSONObject));
    }
}
