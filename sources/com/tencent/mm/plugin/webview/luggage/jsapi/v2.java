package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.jx;
import dl.kx;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v2 extends s5 {
    @Override // zc.c
    public String b() {
        return "openWeApp";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeApp", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            q5Var.a("fail_invalid_data", null);
            return;
        }
        String strOptString = jSONObjectE.optString("currentUrl");
        String strOptString2 = jSONObjectE.optString("preVerifyAppId");
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213341f = context;
        jxVar.f213336a = jSONObjectE.optString("userName");
        jxVar.f213343h = jSONObjectE.optString("appId");
        jxVar.f213337b = jSONObjectE.optString("relativeURL");
        jxVar.f213344i = jSONObjectE.optInt("appVersion", 0);
        jxVar.f213339d = jSONObjectE.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1018);
        jxVar.f213340e = jSONObjectE.optString("sceneNote");
        if (x8.K0(jxVar.f213340e)) {
            jxVar.f213340e = eo.r0.a(strOptString == null ? "" : strOptString);
        }
        jxVar.f213346k = jSONObjectE.optString("downloadURL");
        jxVar.f213338c = jSONObjectE.optInt("openType", 0);
        jxVar.f213347l = jSONObjectE.optString("checkSumMd5");
        jxVar.f213349n = false;
        jxVar.f213350o.f66311f = jSONObjectE.optString("extJsonInfo");
        jxVar.f213351p = jSONObjectE.optString("liteGameInfo");
        jxVar.f213360y = strOptString2;
        if (x8.K0(strOptString2)) {
            jxVar.f213360y = jSONObjectE.optString("sourceAppId");
        }
        jxVar.f213361z = strOptString;
        jxVar.A = jSONObjectE.optString("privateExtraData");
        if (jSONObjectE.has("devuin")) {
            jxVar.f213345j = rj.v.b(jSONObjectE.optString("devuin"));
        }
        startAppBrandUIFromOuterEvent.e();
        kx kxVar = startAppBrandUIFromOuterEvent.f52196h;
        if (kxVar.f213451a) {
            q5Var.a(null, null);
        } else {
            String str2 = kxVar.f213452b;
            q5Var.a(str2 != null ? str2 : "", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
