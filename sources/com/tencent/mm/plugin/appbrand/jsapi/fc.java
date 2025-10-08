package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class fc extends f {
    public static final int CTRL_INDEX = 731;
    public static final String NAME = "saveWaid";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        HashMap map = new HashMap();
        try {
            r90.w4 w4Var = (r90.w4) bv4.n0.c(r90.w4.class);
            jSONObject.toString();
            ((q90.f5) w4Var).getClass();
            SnsMethodCalculate.markStartTimeMs("parseWaidFromJsApi", "com.tencent.mm.feature.sns.WaidHelperService");
            SnsMethodCalculate.markStartTimeMs("parseWaidFromJsApi", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            SnsMethodCalculate.markEndTimeMs("parseWaidFromJsApi", "com.tencent.mm.plugin.sns.waid.WaidHelper");
            SnsMethodCalculate.markEndTimeMs("parseWaidFromJsApi", "com.tencent.mm.feature.sns.WaidHelperService");
            map.put("result", String.valueOf(0));
            lVar.a(i16, r("ok", map));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSaveWaid", "appBrand JsApiSaveWaid, data=" + jSONObject + ", waidNum=0", null);
        } catch (Exception e16) {
            map.put("result", "0");
            lVar.a(i16, r("fail", map));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSaveWaid", "appBrand JsApiSaveWaid, exp=" + e16.toString(), null);
        }
    }
}
