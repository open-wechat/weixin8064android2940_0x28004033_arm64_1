package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.net.Uri;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class w2 extends s5 {
    @Override // zc.c
    public String b() {
        return "openWeAppPage";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenWeAppPage", "invokeInOwn %s", bVar.f443392b.f380908c);
        String strOptString = bVar.f443392b.f380908c.optString("userName");
        String strOptString2 = bVar.f443392b.f380908c.optString("relativeURL");
        if (strOptString2.contains("render_data")) {
            try {
                JSONObject jSONObject = new JSONObject(Uri.parse(strOptString2).getQueryParameter("widgetData"));
                jSONObject.remove("render_data");
                strOptString2 = strOptString2.replaceAll("(widgetData=.*&)|(widgetData=.*$)", "&") + "&widgetData=" + jSONObject.toString();
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenWeAppPage", e16, "", new Object[0]);
            }
        }
        int iOptInt = bVar.f443392b.f380908c.optInt("appVersion", 0);
        String strOptString3 = bVar.f443392b.f380908c.optString("searchId");
        String strOptString4 = bVar.f443392b.f380908c.optString("docId");
        int iOptInt2 = bVar.f443392b.f380908c.optInt("position", 1);
        int iOptInt3 = bVar.f443392b.f380908c.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        String strOptString5 = bVar.f443392b.f380908c.optString("privateExtraData");
        j11.w0 w0Var = new j11.w0();
        if (iOptInt3 == 201 || iOptInt3 == 14 || iOptInt3 == 22) {
            w0Var.f275967k = 1006;
        } else if (iOptInt3 == 3) {
            w0Var.f275967k = 1005;
        } else if (iOptInt3 == 16) {
            w0Var.f275967k = 1042;
        } else if (iOptInt3 == 20) {
            w0Var.f275967k = 1053;
        } else {
            w0Var.f275967k = 1000;
        }
        w0Var.f275968l = bVar.f443392b.f380908c.optString("statSessionId") + ":" + bVar.f443392b.f380908c.optString("statKeywordId") + ":" + strOptString3 + ":" + strOptString4 + ":" + iOptInt2 + ":" + bVar.f443392b.f380908c.optString("subScene");
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        w0Var.f275975s = appBrandLaunchReferrer;
        appBrandLaunchReferrer.f72897g = strOptString5;
        w0Var.f275950a = strOptString;
        w0Var.f275956d = iOptInt;
        w0Var.f275960f = strOptString2;
        ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, w0Var);
        bVar.a();
    }
}
