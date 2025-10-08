package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1342;
    private static final String NAME = "getLastLocationCache";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        cd1.a aVarC = ((se.e) ((cd1.c) lVar.B(cd1.c.class))).c("wgs84", 600000);
        HashMap map = new HashMap(2);
        if (aVarC != null) {
            map.put("latitude", Double.valueOf(aVarC.f22952a));
            map.put("longitude", Double.valueOf(aVarC.f22953b));
            m2.j("MicroMsg.AppBrand.JsApiGetLastLocationCache", "latitude:%f, longitude:%f", Double.valueOf(aVarC.f22952a), Double.valueOf(aVarC.f22953b));
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            lVar.a(i16, t("ok", map));
            return;
        }
        m2.j("MicroMsg.AppBrand.JsApiGetLastLocationCache", "getLocationCache fail", null);
        String str2 = TextUtils.isEmpty(null) ? "fail:jsapi returns empty data" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 107);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str2, jSONObject2));
    }
}
