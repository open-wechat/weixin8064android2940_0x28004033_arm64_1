package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;
import wq4.gr3;
import wq4.hr3;

/* loaded from: classes.dex */
public final class u7 extends f7 {
    private static final int CTRL_INDEX = 620;
    private static final String NAME = "launchApplicationDirectly";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f7, com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: C */
    public void A(com.tencent.mm.plugin.appbrand.t8 t8Var, JSONObject jSONObject, int i16) {
        String strE1 = null;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplicationDirectly", "data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString("schemeUrl");
        String strOptString3 = jSONObject.optString("parameter");
        int iO = com.tencent.mm.sdk.platformtools.x8.O(jSONObject.optString("alertType"), 0);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O(jSONObject.optString("operateDirectly"), 0);
        String strOptString4 = jSONObject.optString("extInfo");
        String strOptString5 = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        String strOptString6 = jSONObject.optString("installSchemeUrl");
        String strOptString7 = jSONObject.optString("fileMd5");
        String strOptString8 = jSONObject.optString("taskName");
        String strOptString9 = jSONObject.optString("sourceInfo");
        String strOptString10 = jSONObject.optString("bizInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "appid : %s, scheme : %s, extinfo:[%s], parameter : %s", strOptString, strOptString2, strOptString4, strOptString3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strOptString) && com.tencent.mm.sdk.platformtools.x8.K0(strOptString2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplicationDirectly", "appid and scheme is null or nil", null);
            t8Var.a(i16, o("fail:appid and scheme is null or nil"));
            return;
        }
        String appId = t8Var.getAppId();
        com.tencent.mm.plugin.appbrand.page.p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            strE1 = p5VarL0.e1();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLaunchApplicationDirectly", "getCurrentPageView is null", null);
        }
        Bundle bundle = new Bundle();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strE1)) {
            try {
                bundle.putString("current_page_url", URLEncoder.encode(strE1, rv.f32703b));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        bundle.putString("current_page_appid", appId);
        bundle.putString("current_page_biz_info", strOptString10);
        bundle.putString("current_page_source_info", strOptString9);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gr3();
        lVar.f66575b = new hr3();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/checklaunchapp";
        lVar.f66577d = 1125;
        gr3 gr3Var = (gr3) lVar.a().f66620a.f66594a;
        gr3Var.f400208d = appId;
        gr3Var.f400209e = strOptString;
        int i17 = ((com.tencent.mm.plugin.appbrand.k6) t8Var.getRuntime()).H1().f82713f;
        gr3Var.f400210f = i17;
        gr3Var.f400211g = strE1;
        gr3Var.f400212h = strOptString2;
        gr3Var.f400213i = iO;
        gr3Var.f400214m = 1;
        gr3Var.f400215n = iO2;
        gr3Var.f400216o = strOptString6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLaunchApplicationDirectly", "run cgi to check(appId : %s, toAppId : %s, scene : %s, url : %s, schemeUrl : %s, alertType : %s, operateDirectly : %s)", appId, strOptString, Integer.valueOf(i17), gr3Var.f400211g, gr3Var.f400212h, Integer.valueOf(gr3Var.f400213i), Integer.valueOf(gr3Var.f400215n));
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new l7(this, t8Var, i16, strOptString2, strOptString, strOptString3, strOptString6, strOptString8, strOptString7, strOptString5, bundle, strOptString4));
    }
}
