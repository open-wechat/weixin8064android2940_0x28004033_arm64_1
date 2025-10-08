package com.tencent.mm.plugin.appbrand.jsapi.wccoin;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1101;
    public static final String NAME = "buyWCCoin";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsapi.c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        try {
        } catch (Exception e16) {
            m2.m("safeGetString", "", e16);
        }
        String string = jSONObject.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) ? jSONObject.getString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) : null;
        if (string == null || string.length() == 0) {
            m2.j("MicroMsg.JsApiBuyWCCoin", "[WeCoin] doBuyWCCoin scene is null", null);
            String str = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            String str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i16, u(str2, jSONObject2));
            return;
        }
        BuyWCCoinRequest buyWCCoinRequest = new BuyWCCoinRequest();
        buyWCCoinRequest.r(Integer.parseInt(string));
        String strOptString = jSONObject.optString("mode");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        buyWCCoinRequest.o(strOptString);
        String strOptString2 = jSONObject.optString("panelShowType");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        buyWCCoinRequest.p(strOptString2);
        String strOptString3 = jSONObject.optString("productId");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        buyWCCoinRequest.q(strOptString3);
        String strOptString4 = jSONObject.optString("agreementVersion");
        kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
        buyWCCoinRequest.i(strOptString4);
        String strOptString5 = jSONObject.optString("customCount");
        kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
        buyWCCoinRequest.m(strOptString5);
        try {
        } catch (Exception e18) {
            m2.m("safeGetString", "", e18);
        }
        String string2 = jSONObject.has("businessId") ? jSONObject.getString("businessId") : null;
        buyWCCoinRequest.l(d8.a(string2));
        try {
        } catch (Exception e19) {
            m2.m("safeGetInt", "", e19);
        }
        long j16 = jSONObject.has("diffWecoinCount") ? jSONObject.getLong("diffWecoinCount") : 0L;
        buyWCCoinRequest.n(j16);
        p pVar = new p(c0Var, i16, this);
        Context context = c0Var.getContext();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, buyWCCoinRequest, pVar, null);
    }
}
