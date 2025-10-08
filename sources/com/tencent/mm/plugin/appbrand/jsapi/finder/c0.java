package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import org.json.JSONObject;
import wq4.vi2;

/* loaded from: classes8.dex */
public final class c0 extends com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.w {
    public static final int CTRL_INDEX = 1149;
    public static final String NAME = "navigateToMiniProgramForFinderProductShare";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s
    public void D(com.tencent.mm.plugin.appbrand.config.k builder, JSONObject data) {
        kotlin.jvm.internal.o.g(builder, "builder");
        kotlin.jvm.internal.o.g(data, "data");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("uiParam");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = data.optJSONObject("halfPage");
        }
        kotlin.jvm.internal.o.d(jSONObjectOptJSONObject);
        if (!jSONObjectOptJSONObject.has("width")) {
            builder.f73100c = -1;
        }
        if (!jSONObjectOptJSONObject.has("height")) {
            builder.f73099b = -1;
            builder.f73116s = false;
        }
        String strValueOf = String.valueOf(data.hashCode());
        builder.f73111n = true;
        builder.f73118u = new HalfScreenConfig.ShareActionConfig(true, strValueOf);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.w, com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s
    public com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g E(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16) {
        JSONObject jSONObjectOptJSONObject;
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.g gVarE = super.E(yVar, jSONObject, i16);
        if (yVar == null) {
            return gVarE;
        }
        JSONObject jSONObjectOptJSONObject2 = (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject(WxaLiteAppInfo.KEY_EXTRA_DATA)) == null) ? null : jSONObjectOptJSONObject.optJSONObject("shareProductItem");
        if (jSONObjectOptJSONObject2 == null) {
            return gVarE;
        }
        String strValueOf = String.valueOf(jSONObject.hashCode());
        vi2 vi2Var = new vi2();
        vi2Var.set(5, jSONObjectOptJSONObject2.optString("appId"));
        vi2Var.set(6, jSONObjectOptJSONObject2.optString("pagePath"));
        vi2Var.set(1, jSONObjectOptJSONObject2.optString("finderUsername"));
        vi2Var.set(7, jSONObjectOptJSONObject2.optString("productId"));
        vi2Var.set(8, jSONObjectOptJSONObject2.optString("coverUrl"));
        vi2Var.set(10, Integer.valueOf(jSONObjectOptJSONObject2.optInt("marketPrice")));
        vi2Var.set(11, Integer.valueOf(jSONObjectOptJSONObject2.optInt("sellingPrice")));
        vi2Var.set(13, jSONObjectOptJSONObject2.optString("platformName"));
        vi2Var.set(17, jSONObjectOptJSONObject2.optString("ecSource"));
        vi2Var.set(18, jSONObjectOptJSONObject2.optString("sellingPriceWording"));
        return new b0(gVarE, yVar, strValueOf, vi2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.y r5, org.json.JSONObject r6, int r7) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invoke data:"
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r1 = ",callbackId:"
            r0.append(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.AppBrand.JsApiNavigateToMiniProgramForFinderProductShare"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            java.lang.String r0 = "halfPage"
            r1 = 1
            r2 = 0
            if (r6 == 0) goto L2a
            boolean r3 = r6.has(r0)
            if (r3 != r1) goto L2a
            r3 = r1
            goto L2b
        L2a:
            r3 = r2
        L2b:
            if (r3 != 0) goto L3c
            if (r6 == 0) goto L39
            java.lang.String r3 = "uiParam"
            boolean r3 = r6.has(r3)
            if (r3 != r1) goto L39
            goto L3a
        L39:
            r1 = r2
        L3a:
            if (r1 == 0) goto L41
        L3c:
            java.lang.String r1 = "mode"
            r6.put(r1, r0)
        L41:
            super.A(r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.finder.c0.A(com.tencent.mm.plugin.appbrand.y, org.json.JSONObject, int):void");
    }
}
