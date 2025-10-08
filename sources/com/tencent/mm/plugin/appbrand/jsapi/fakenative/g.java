package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.n {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.n, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, JSONObject jSONObject, int i16) {
        String str = i6.b(c0Var.getRuntime().f70470m).f73913i;
        m2.j("MicroMsg.JsApiNavigateBackMiniProgramWC", "navigate back miniprogram, businessType:%s", str);
        if (!x8.K0(str)) {
            String strOptString = jSONObject.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
            m2.j("MicroMsg.JsApiNavigateBackMiniProgramWC", "navigate back MiniProgram, businessType:%s", str);
            z.f(c0Var.getRuntime(), str, 0, strOptString);
            i6.a(c0Var.getAppId()).f73916l = true;
        }
        z.d((k6) c0Var.getRuntime(), h0.BackByJsApi);
        super.A(c0Var, jSONObject, i16);
    }
}
