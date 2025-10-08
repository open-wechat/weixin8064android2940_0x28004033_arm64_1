package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.zb;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class v3 extends r5 {
    public static void f(v3 v3Var, String str, JSONObject jSONObject, ns1.c cVar, q5 q5Var) {
        v3Var.getClass();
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
        return zb.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiResumeDownloadTask", "invokeInMM", null);
        if (com.tencent.mm.plugin.webview.luggage.util.a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiResumeDownloadTask", "resumeDownloadTask isTeenMode and ignore", null);
            com.tencent.mm.plugin.webview.luggage.util.a.b(context);
            q5Var.a("cancel", null);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong("download_id");
            if (jOptLong <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiResumeDownloadTask", "fail, invalid downloadId = " + jOptLong, null);
                q5Var.a("invalid_downloadid", null);
                return;
            }
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
            int iOptInt2 = jSONObject.optInt("uiarea");
            int iOptInt3 = jSONObject.optInt("notice_id");
            int iOptInt4 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
            int iOptInt5 = jSONObject.optInt("download_type", 1);
            boolean z16 = jSONObject.optInt("ignoreNetwork", 0) == 1;
            boolean zOptBoolean = jSONObject.optBoolean("show_wifi_download_btn", false);
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
            aVarC.field_scene = iOptInt;
            aVarC.field_uiarea = iOptInt2;
            aVarC.field_noticeId = iOptInt3;
            aVarC.field_ssid = iOptInt4;
            aVarC.field_downloadType = iOptInt5;
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
            ns1.c cVar = new ns1.c();
            cVar.a(aVarC);
            cVar.f314013j = 0L;
            ((gx.r1) ((hx.t1) bv4.n0.c(hx.t1.class))).getClass();
            ns1.b.c(10, cVar);
            boolean zOptBoolean2 = jSONObject.optBoolean("use_downloader_widget", false);
            boolean zOptBoolean3 = jSONObject.optBoolean("download_in_wifi", false);
            if (zOptBoolean2) {
                hx.a2 a2Var = (hx.a2) bv4.n0.c(hx.a2.class);
                u3 u3Var = new u3(this, zOptBoolean, cVar, q5Var);
                ((gx.c2) a2Var).getClass();
                com.tencent.mm.plugin.downloader.model.j1.f(context, jOptLong, zOptBoolean3, z16, zOptBoolean, u3Var);
                return;
            }
            if (com.tencent.mm.sdk.platformtools.w4.i(context) == 0) {
                g(jSONObject, jOptLong, q5Var);
                return;
            }
            if (!zOptBoolean) {
                tw4.e1.C(context, context.getString(R.string.l5x), context.getString(R.string.l5y), context.getString(R.string.l5q), context.getString(R.string.f46319sg), false, new s3(this, jSONObject, jOptLong, q5Var), new t3(this, q5Var), R.color.aaq);
                return;
            }
            hx.a2 a2Var2 = (hx.a2) bv4.n0.c(hx.a2.class);
            r3 r3Var = new r3(this, cVar, q5Var);
            ((gx.c2) a2Var2).getClass();
            com.tencent.mm.plugin.downloader.model.j1.h(context, jOptLong, z16, r3Var);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiResumeDownloadTask", "paras data error: " + e16.getMessage(), null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }

    public final void g(JSONObject jSONObject, long j16, q5 q5Var) {
        ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(j16);
        if (aVarC != null && aVarC.field_fromDownloadApp) {
            aVarC.field_fromDownloadApp = false;
            aVarC.field_showNotification = true;
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        if (com.tencent.mm.plugin.downloader.model.r0.i().w(j16)) {
            q5Var.a(null, null);
        } else {
            q5Var.a("fail", null);
        }
    }
}
