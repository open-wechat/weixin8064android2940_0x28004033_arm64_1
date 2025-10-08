package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GameDownloadReport4WebViewEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ne;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l extends s5 {
    public static void f(l lVar, String str, JSONObject jSONObject, ns1.c cVar, q5 q5Var) {
        lVar.getClass();
        if (jSONObject != null && jSONObject.optBoolean("show_wifi_download_btn", false)) {
            if (jSONObject.optInt("reserve_for_wifi", 0) == 1) {
                ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
                ns1.b.c(12, cVar);
            }
            jSONObject.remove("show_wifi_download_btn");
        }
        q5Var.a(str, jSONObject);
    }

    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddDownloadTaskStraight", "invokeInMM", null);
        if (com.tencent.mm.plugin.webview.luggage.util.a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddDownloadTaskStraight", "addDownloadTaskStraight isTeenMode and ignore", null);
            com.tencent.mm.plugin.webview.luggage.util.a.b(context);
            q5Var.a("cancel", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("task_url");
            long jOptLong = jSONObject.optLong("task_size");
            if (x8.K0(strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddDownloadTaskStraight", "url is null", null);
                q5Var.a("fail", null);
                return;
            }
            String strOptString2 = jSONObject.optString("appid");
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
            int iOptInt2 = jSONObject.optInt("download_type", 1);
            int iOptInt3 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
            int iOptInt4 = jSONObject.optInt("uiarea");
            int iOptInt5 = jSONObject.optInt("notice_id");
            String strOptString3 = jSONObject.optString("extInfo");
            boolean zOptBoolean = jSONObject.optBoolean("show_wifi_download_btn", false);
            boolean z16 = false;
            ns1.c cVar = new ns1.c(strOptString2, iOptInt, strOptString3, iOptInt4, iOptInt3, iOptInt5, iOptInt2);
            ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
            ns1.b.c(9, cVar);
            String strOptString4 = jSONObject.optString("currentUrl");
            if (jSONObject.optBoolean("use_downloader_widget", false)) {
                com.tencent.mm.plugin.downloader_app.model.a aVarB = com.tencent.mm.plugin.downloader_app.model.a.b(jSONObject);
                hx.a2 a2Var = (hx.a2) bv4.n0.c(hx.a2.class);
                k kVar = new k(this, zOptBoolean, cVar, q5Var);
                ((gx.c2) a2Var).getClass();
                com.tencent.mm.plugin.downloader.model.j1.c(context, aVarB, zOptBoolean, kVar);
                return;
            }
            if (!com.tencent.mm.sdk.platformtools.w4.s(context)) {
                q5Var.a("fail_network_not_connected", null);
                com.tencent.mm.plugin.webview.luggage.util.g.f(new e(this, context));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddDownloadTaskStraight", " fail, network not ready", null);
                return;
            }
            if (!eo.i.b()) {
                q5Var.a("sdcard_not_ready", null);
                com.tencent.mm.plugin.webview.luggage.util.g.f(new f(this, context));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddDownloadTaskStraight", " fail, sdcard not ready", null);
                return;
            }
            if (jOptLong > 0) {
                ((gx.t1) ((hx.u1) bv4.n0.c(hx.u1.class))).getClass();
                if (!com.tencent.mm.plugin.downloader.model.u0.a(jOptLong)) {
                    ((gx.t1) ((hx.u1) bv4.n0.c(hx.u1.class))).getClass();
                    if (!com.tencent.mm.plugin.downloader.model.u0.c(jOptLong)) {
                        q5Var.a("has_not_enough_space", null);
                        com.tencent.mm.plugin.webview.luggage.util.g.f(new g(this, context));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddDownloadTaskStraight", "fail, not enough space, require size = " + jOptLong, null);
                        return;
                    }
                }
            }
            if (com.tencent.mm.sdk.platformtools.w4.i(context) == 0) {
                z16 = true;
            }
            if (z16) {
                g(context, jSONObject, q5Var);
                return;
            }
            if (!zOptBoolean) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14217, strOptString2, 4, strOptString4, strOptString, 3);
                tw4.e1.C(context, context.getString(R.string.l5x), context.getString(R.string.l5y), context.getString(R.string.l5q), context.getString(R.string.f46319sg), false, new i(this, strOptString2, strOptString4, strOptString, context, jSONObject, q5Var), new j(this, strOptString2, strOptString4, strOptString, q5Var), R.color.aaq);
                return;
            }
            com.tencent.mm.plugin.downloader_app.model.a aVarB2 = com.tencent.mm.plugin.downloader_app.model.a.b(jSONObject);
            hx.a2 a2Var2 = (hx.a2) bv4.n0.c(hx.a2.class);
            h hVar = new h(this, cVar, q5Var);
            ((gx.c2) a2Var2).getClass();
            com.tencent.mm.plugin.downloader.model.j1.j(context, aVarB2, hVar);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddDownloadTaskStraight", "paras data error: " + e16.getMessage(), null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void g(Context context, JSONObject jSONObject, q5 q5Var) {
        long jB;
        GameDownloadReport4WebViewEvent gameDownloadReport4WebViewEvent = new GameDownloadReport4WebViewEvent();
        String strOptString = jSONObject.optString("task_name");
        String strOptString2 = jSONObject.optString("task_url");
        String strOptString3 = jSONObject.optString("alternative_url");
        long jOptLong = jSONObject.optLong("task_size");
        String strOptString4 = jSONObject.optString("file_md5");
        String strOptString5 = jSONObject.optString("extInfo");
        String strOptString6 = jSONObject.optString("fileType");
        String strOptString7 = jSONObject.optString("appid");
        String strOptString8 = jSONObject.optString("package_name");
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        int iOptInt2 = jSONObject.optInt("downloader_type", 1);
        int iOptInt3 = jSONObject.optInt("download_type", 1);
        int iOptInt4 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
        int iOptInt5 = jSONObject.optInt("uiarea");
        int iOptInt6 = jSONObject.optInt("notice_id");
        ne neVar = gameDownloadReport4WebViewEvent.f51706g;
        neVar.f213664a = strOptString2;
        neVar.f213665b = strOptString4;
        neVar.f213667d = strOptString5;
        neVar.f213666c = strOptString7;
        neVar.f213668e = iOptInt;
        gameDownloadReport4WebViewEvent.e();
        com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
        t0Var.f91787a = strOptString2;
        t0Var.f91788b = strOptString3;
        t0Var.f91789c = jOptLong;
        t0Var.f91790d = strOptString;
        t0Var.f91791e = strOptString4;
        t0Var.f91793g = strOptString7;
        t0Var.f91794h = strOptString8;
        t0Var.f91795i = true;
        t0Var.f91792f = x8.O(strOptString6, 1);
        t0Var.f91798l = iOptInt;
        t0Var.f91808v = iOptInt3;
        t0Var.f91805s = iOptInt4;
        t0Var.f91807u = iOptInt5;
        t0Var.f91806t = iOptInt6;
        if (iOptInt2 == 1) {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().c(t0Var);
        } else {
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            jB = com.tencent.mm.plugin.downloader.model.r0.i().b(t0Var);
        }
        if (jB <= 0) {
            q5Var.a("fail", null);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("download_id", jB);
            q5Var.a(null, jSONObject2);
        } catch (JSONException unused) {
            q5Var.a(null, null);
        }
    }
}
