package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;
import wq4.gr3;
import wq4.hr3;

/* loaded from: classes.dex */
public class d2 extends s5 {
    @Override // zc.c
    public String b() {
        return "launchApplication";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "invokeInMM", null);
        JSONObject jSONObjectE = com.tencent.mm.plugin.webview.luggage.util.g.e(str);
        if (jSONObjectE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplication", "data is null", null);
            q5Var.a("fail", null);
            return;
        }
        String strOptString = jSONObjectE.optString("appID");
        String strOptString2 = jSONObjectE.optString("schemeUrl");
        String strOptString3 = jSONObjectE.optString("parameter");
        String strOptString4 = jSONObjectE.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        String strOptString5 = jSONObjectE.optString("signature");
        int iOptInt = jSONObjectE.optInt("alertType");
        String strOptString6 = jSONObjectE.optString("extInfo");
        String strOptString7 = jSONObjectE.optString("sourceInfo");
        String strOptString8 = jSONObjectE.optString("bizInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "doLaunchApplication, appid : %s, scheme : %s, extinfo:[%s], parameter : %s, pkg:%s, signature:%s", strOptString, strOptString2, strOptString6, strOptString3, strOptString4, strOptString5);
        if (x8.K0(strOptString) && x8.K0(strOptString2) && x8.K0(strOptString4)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplication", "appid and scheme is null or nil", null);
            q5Var.a("fail", null);
            return;
        }
        String strOptString9 = jSONObjectE.optString("preVerifyAppId");
        String strOptString10 = jSONObjectE.optString("currentUrl");
        Bundle bundle = new Bundle();
        try {
            bundle.putString("current_page_url", URLEncoder.encode(strOptString10, rv.f32703b));
        } catch (UnsupportedEncodingException unused) {
        }
        bundle.putString("current_page_appid", strOptString9);
        bundle.putString("current_page_biz_info", strOptString8);
        bundle.putString("current_page_source_info", strOptString7);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gr3();
        lVar.f66575b = new hr3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/checklaunchapp";
        lVar.f66577d = 1125;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        gr3 gr3Var = (gr3) oVarA.f66620a.f66594a;
        gr3Var.f400208d = strOptString9;
        gr3Var.f400209e = strOptString;
        gr3Var.f400210f = 0;
        gr3Var.f400211g = strOptString10;
        gr3Var.f400212h = strOptString2;
        gr3Var.f400213i = iOptInt;
        gr3Var.f400214m = 0;
        gr3Var.f400217p = strOptString4;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplication", "run cgi to check(appId : %s, toAppId : %s, scene : %s, url : %s, schemeUrl : %s, alertType : %s)", strOptString9, strOptString, 0, gr3Var.f400211g, gr3Var.f400212h, Integer.valueOf(gr3Var.f400213i));
        com.tencent.mm.modelbase.c3.d(oVarA, new c2(this, q5Var, strOptString2, context, bundle, strOptString4, strOptString5, strOptString3, strOptString6, strOptString), false);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
