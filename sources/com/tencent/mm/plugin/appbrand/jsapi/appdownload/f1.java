package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;
import wq4.gr3;
import wq4.hr3;

/* loaded from: classes.dex */
public class f1 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 665;
    private static final String NAME = "launchApplicationForNative";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String strE1;
        t8 t8Var = (t8) lVar;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiLaunchApplicationForNative", "data is null", null);
            t8Var.a(i16, o("fail:data is null"));
            return;
        }
        String strOptString = jSONObject.optString("appId");
        String strOptString2 = jSONObject.optString("schemeUrl");
        String strOptString3 = jSONObject.optString("parameter");
        int iO = x8.O(jSONObject.optString("alertType"), 0);
        int iO2 = x8.O(jSONObject.optString("operateDirectly"), 0);
        String strOptString4 = jSONObject.optString("extInfo");
        String strOptString5 = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        String strOptString6 = jSONObject.optString("signature");
        String strOptString7 = jSONObject.optString("sourceInfo");
        String strOptString8 = jSONObject.optString("bizInfo");
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "doLaunchApplication, appid : %s, scheme : %s, extinfo:[%s], parameter : %s, pkg:%s, signature:%s", strOptString, strOptString2, strOptString4, strOptString3, strOptString5, strOptString6);
        if (x8.K0(strOptString) && x8.K0(strOptString2) && x8.K0(strOptString5)) {
            m2.e("MicroMsg.JsApiLaunchApplicationForNative", "appid and scheme is null or nil", null);
            t8Var.a(i16, o("fail:appid and scheme is null or nil"));
            return;
        }
        String appId = t8Var.getAppId();
        p5 p5VarL0 = t8Var.l0();
        if (p5VarL0 != null) {
            strE1 = p5VarL0.e1();
        } else {
            m2.e("MicroMsg.JsApiLaunchApplicationForNative", "getCurrentPageView is null", null);
            strE1 = null;
        }
        Bundle bundle = new Bundle();
        if (!x8.K0(strE1)) {
            try {
                bundle.putString("current_page_url", URLEncoder.encode(strE1, rv.f32703b));
            } catch (UnsupportedEncodingException unused) {
            }
        }
        bundle.putString("current_page_appid", appId);
        bundle.putString("current_page_biz_info", strOptString8);
        bundle.putString("current_page_source_info", strOptString7);
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66574a = new gr3();
        lVar2.f66575b = new hr3();
        lVar2.f66576c = "/cgi-bin/mmbiz-bin/checklaunchapp";
        lVar2.f66577d = 1125;
        gr3 gr3Var = (gr3) lVar2.a().f66620a.f66594a;
        gr3Var.f400208d = appId;
        gr3Var.f400209e = strOptString;
        int i17 = ((k6) t8Var.getRuntime()).H1().f82713f;
        gr3Var.f400210f = i17;
        gr3Var.f400211g = strE1;
        gr3Var.f400212h = strOptString2;
        gr3Var.f400213i = iO;
        gr3Var.f400214m = 1;
        gr3Var.f400215n = iO2;
        gr3Var.f400217p = strOptString5;
        m2.j("MicroMsg.JsApiLaunchApplicationForNative", "run cgi to check(appId : %s, toAppId : %s, scene : %s, url : %s, schemeUrl : %s, alertType : %s, operateDirectly : %s)", appId, strOptString, Integer.valueOf(i17), gr3Var.f400211g, gr3Var.f400212h, Integer.valueOf(gr3Var.f400213i), Integer.valueOf(gr3Var.f400215n));
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar2.a(), new a1(this, t8Var, i16, strOptString2, bundle, strOptString5, strOptString6, strOptString3, strOptString, strOptString4));
    }
}
