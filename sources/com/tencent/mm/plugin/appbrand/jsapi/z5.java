package com.tencent.mm.plugin.appbrand.jsapi;

import com.eclipsesource.mmv8.snapshot.Utils;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaDynamicInfo$Setting;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class z5 extends f {
    public static final int CTRL_INDEX = 927;
    public static final String NAME = "getAppContact";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        h21.b5 b5VarB;
        WxaAttributes$WxaDynamicInfo$Setting wxaAttributes$WxaDynamicInfo$Setting;
        com.tencent.mm.plugin.appbrand.t8 t8Var = (com.tencent.mm.plugin.appbrand.t8) lVar;
        if (t8Var == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString(gl.d4.COL_USERNAME);
        String strOptString2 = jSONObject.optString("appid");
        HashMap map = null;
        if (!Utils.isNullOrEmpty(strOptString) || !Utils.isNullOrEmpty(strOptString2)) {
            if (Utils.isNullOrEmpty(strOptString)) {
                b5VarB = h21.c5.f258142b.b(strOptString2, new String[0]);
            } else {
                h21.c5 c5Var = h21.c5.f258142b;
                c5Var.getClass();
                b5VarB = c5Var.c(null, String.format("%s=?", gl.d4.COL_USERNAME), new String[]{strOptString});
            }
            h21.b5 b5Var = b5VarB;
            HashMap map2 = new HashMap();
            if (b5Var != null) {
                HashMap map3 = new HashMap();
                map3.put("nickName", b5Var.field_nickname);
                map3.put("iconUrl", b5Var.field_brandIconURL);
                map3.put("appId", b5Var.field_appId);
                map3.put(gl.d4.COL_USERNAME, b5Var.field_username);
                WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfoF0 = b5Var.F0();
                map3.put("weappVersion", wxaAttributes$WxaVersionInfoF0 != null ? Integer.valueOf(wxaAttributes$WxaVersionInfoF0.f73023d) : null);
                map3.put("signature", b5Var.field_signature);
                map3.put("debugMode", Integer.valueOf(t8Var.getRuntime().a0().f72851g));
                h21.p4 p4VarD0 = b5Var.D0();
                h21.u4 u4VarE0 = b5Var.E0();
                HashMap map4 = new HashMap();
                map4.put("originalRedirectUrl", p4VarD0 != null ? p4VarD0.f258302o : null);
                map4.put("appServiceType", p4VarD0 != null ? Integer.valueOf(p4VarD0.f258291d) : null);
                map4.put("originalFlag", p4VarD0 != null ? Integer.valueOf(p4VarD0.f258301n) : null);
                map4.put("brandOfficialFlag", (u4VarE0 == null || (wxaAttributes$WxaDynamicInfo$Setting = u4VarE0.f258385a) == null) ? null : Integer.valueOf(wxaAttributes$WxaDynamicInfo$Setting.H));
                map4.put("relievedBuyFlag", p4VarD0 != null ? Integer.valueOf(p4VarD0.f258304q) : null);
                map4.put("flagshipFlag", p4VarD0 != null ? Integer.valueOf(p4VarD0.f258305r) : null);
                try {
                    map4.put("gameIconFlagList", new JSONArray(p4VarD0 != null ? p4VarD0.f258303p : null));
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("JsApiGetAppContact", "gameIconFlagList Failed to parse JSON: " + e16.getMessage(), null);
                }
                map4.put("tagsInfo", ys4.c.a(h21.t2.f258374a));
                map3.put("appBrandInfo", map4);
                com.tencent.mm.sdk.platformtools.m2.j("JsApiGetAppContact", "get contact from profile, nickName=%s, iconUrl=%s, appId=%s, username=%s, weappVersion=%s, signature=%s, debugMode=%d", b5Var.field_nickname, b5Var.field_brandIconURL, b5Var.field_appId, b5Var.field_username, b5Var.field_versionInfo, b5Var.field_signature, Integer.valueOf(t8Var.getRuntime().a0().f72851g));
                map = map3;
            }
            map2.put(LiteAppCenter.FRAMEWORK_TYPE_BASE, map);
            t8Var.a(i16, r("ok", map2));
            return;
        }
        String strOptString3 = jSONObject.optString("keyPath");
        com.tencent.mm.sdk.platformtools.m2.j("JsApiGetAppContact", "keyPath=" + strOptString3, null);
        h21.b5 b5VarB2 = h21.c5.f258142b.b(t8Var.getAppId(), new String[0]);
        if (b5VarB2 != null) {
            kotlin.jvm.internal.o.d(strOptString3);
            List listB0 = wk5.n0.b0(strOptString3, new String[]{"."}, false, 0, 6, null);
            try {
                JSONObject jSONObject2 = new JSONObject(b5VarB2.I0());
                Iterator it = listB0.iterator();
                Object objOpt = null;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    if (jSONObject2 == null) {
                        objOpt = null;
                        break;
                    }
                    if (jSONObject2.has(str)) {
                        objOpt = jSONObject2.opt(str);
                        if (objOpt == null) {
                            objOpt = "";
                        }
                    } else {
                        objOpt = null;
                    }
                    jSONObject2 = objOpt instanceof JSONObject ? objOpt : null;
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append("next=");
                sb6.append(objOpt == null ? "is null" : String.valueOf(objOpt));
                com.tencent.mm.sdk.platformtools.m2.j("JsApiGetAppContact", sb6.toString(), null);
                if (objOpt == null) {
                    t8Var.a(i16, o("fail: keyPath not found"));
                    return;
                }
                HashMap map5 = new HashMap();
                map5.put("data", objOpt);
                t8Var.a(i16, r("ok", map5));
            } catch (JSONException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("JsApiGetAppContact", e17.getMessage(), null);
                t8Var.a(i16, o("fail:internal error"));
            }
        }
    }
}
