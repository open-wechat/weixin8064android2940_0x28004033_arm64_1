package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u1 extends f {
    private static final int CTRL_INDEX = 1538;
    private static final String NAME = "getMenuControlBytes";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.k6 k6VarT1;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.plugin.appbrand.page.h7 h7VarL0 = c0Var != null ? c0Var.l0() : null;
        AppBrandSysConfigWC appBrandSysConfigWCI0 = (h7VarL0 == null || (k6VarT1 = h7VarL0.T1()) == null) ? null : k6VarT1.i0();
        byte[] bArr = appBrandSysConfigWCI0 != null ? appBrandSysConfigWCI0.f72913r1 : null;
        JSONArray jSONArray = new JSONArray();
        if (bArr != null) {
            for (byte b16 : bArr) {
                jSONArray.put(b16 & 255);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSApiGetMenuControlBytes", "getMenuControlBytes: " + jSONArray, null);
        if (c0Var != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("controlBytes", jSONArray);
            String str = TextUtils.isEmpty(null) ? "ok" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i16, u(str, jSONObject2));
        }
    }
}
