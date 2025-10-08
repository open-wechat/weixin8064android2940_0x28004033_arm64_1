package com.tencent.mm.plugin.appbrand.jsapi.game;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.jsapi.game.JsApiOpenGameDetail$OpenGameDetailTask;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class f extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1438;
    private static final String NAME = "openGameDetail";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String strF1;
        t8 t8Var = (t8) lVar;
        if (jSONObject == null) {
            String str = TextUtils.isEmpty("invalid_data") ? "fail:jsapi invalid request data" : "invalid_data";
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i16, u(str, jSONObject2));
            return;
        }
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString("promotionId");
        String appId = t8Var.getAppId();
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            strF1 = p5VarL0.f1();
        } else {
            m2.e("MicroMsg.JsApiOpenGameDetail", "getCurrentPageView is null", null);
            strF1 = "";
        }
        m2.j("MicroMsg.JsApiOpenGameDetail", "JsApiOpenGameDetail appId:%s, promotionId:%s, url:%s", strOptString, strOptString2, strF1);
        JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailRequest openGameDetailRequest = new JsApiOpenGameDetail$OpenGameDetailTask.OpenGameDetailRequest();
        openGameDetailRequest.f76455d = appId;
        openGameDetailRequest.f76456e = strF1;
        openGameDetailRequest.f76457f = strOptString;
        openGameDetailRequest.f76458g = strOptString2;
        a aVar = new a(this, t8Var, i16);
        Context context = t8Var.getContext();
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, openGameDetailRequest, aVar, null);
    }
}
