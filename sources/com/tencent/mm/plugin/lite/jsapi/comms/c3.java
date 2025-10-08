package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.vi2;

/* loaded from: classes8.dex */
public class c3 extends v2 {

    /* renamed from: h */
    public static final HashMap f135014h = new HashMap();

    @Override // com.tencent.mm.plugin.lite.jsapi.comms.v2, qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        super.a(str, jSONObject, z16);
    }

    @Override // com.tencent.mm.plugin.lite.jsapi.comms.v2
    public HalfScreenConfig.ShareActionConfig y(JSONObject jSONObject) {
        if (!jSONObject.has("shareProductItem")) {
            return HalfScreenConfig.ShareActionConfig.f72968f;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("shareProductItem");
        vi2 vi2Var = new vi2();
        vi2Var.set(5, jSONObjectOptJSONObject.optString("appId"));
        vi2Var.set(6, jSONObjectOptJSONObject.optString("pagePath"));
        vi2Var.set(7, jSONObjectOptJSONObject.optString("productId"));
        vi2Var.set(8, jSONObjectOptJSONObject.optString("coverUrl"));
        vi2Var.set(9, jSONObjectOptJSONObject.optString("productTitle"));
        vi2Var.set(10, Integer.valueOf(jSONObjectOptJSONObject.optInt("marketPrice")));
        vi2Var.set(11, Integer.valueOf(jSONObjectOptJSONObject.optInt("sellingPrice")));
        vi2Var.set(1, jSONObjectOptJSONObject.optString("finderUsername"));
        vi2Var.set(12, jSONObjectOptJSONObject.optString("platformHeadImg"));
        vi2Var.set(13, jSONObjectOptJSONObject.optString("platformName"));
        vi2Var.set(17, jSONObjectOptJSONObject.optString("ecSource"));
        vi2Var.set(28, jSONObjectOptJSONObject.optString("entranceGMsgID", ""));
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiNavigateToMiniProgramForFinderProductShare", "fillTraceInfoToShareObject " + vi2Var.getString(28), null);
        String strValueOf = String.valueOf(jSONObjectOptJSONObject.hashCode());
        f135014h.put(strValueOf, vi2Var);
        return new HalfScreenConfig.ShareActionConfig(true, strValueOf);
    }

    @Override // com.tencent.mm.plugin.lite.jsapi.comms.v2
    public j11.z0 z(boolean z16) {
        return new b3(this, z16);
    }
}
