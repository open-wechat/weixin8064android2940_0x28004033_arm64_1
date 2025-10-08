package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;
import org.json.JSONObject;
import wq4.ok6;

/* loaded from: classes4.dex */
public final class ie implements e65.f {

    /* renamed from: a */
    public final /* synthetic */ String f76527a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f76528b;

    /* renamed from: c */
    public final /* synthetic */ int f76529c;

    /* renamed from: d */
    public final /* synthetic */ je f76530d;

    public ie(String str, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16, je jeVar) {
        this.f76527a = str;
        this.f76528b = t8Var;
        this.f76529c = i16;
        this.f76530d = jeVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        ok6 ok6Var = (ok6) obj;
        je jeVar = this.f76530d;
        int i16 = this.f76529c;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f76528b;
        String str = this.f76527a;
        if (ok6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.FULLSDK.JsApiVerifyPlugin", str + " null response", null);
            t8Var.a(i16, jeVar.o("fail:internal error"));
            return;
        }
        if (ok6Var.BaseResponse.f403044d != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.FULLSDK.JsApiVerifyPlugin", str + " cgi failed, errCode = %d, errMsg = %s", Integer.valueOf(ok6Var.BaseResponse.f403044d), ok6Var.BaseResponse.f403045e);
            StringBuilder sb6 = new StringBuilder("fail cgi fail Ret=");
            sb6.append(ok6Var.BaseResponse.f403044d);
            t8Var.a(i16, jeVar.o(sb6.toString()));
            return;
        }
        HashMap map = new HashMap();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.WXA.FULLSDK.JsApiVerifyPlugin", str + " cgi ok, dataSize[" + ok6Var.f406639d.length() + ']', null);
            map.put("data", new JSONObject(ok6Var.f406639d));
            t8Var.a(i16, jeVar.r("ok", map));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WXA.FULLSDK.JsApiVerifyPlugin", str + " cgi ok but get exception[" + e16 + ']', null);
            StringBuilder sb7 = new StringBuilder("fail:internal error ");
            sb7.append(e16);
            t8Var.a(i16, jeVar.o(sb7.toString()));
        }
    }
}
