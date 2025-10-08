package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y2 extends r5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong("download_id");
            if (jOptLong <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPauseDownloadTask", "fail, invalid downloadId = " + jOptLong, null);
                q5Var.a("invalid_downloadid", null);
                return;
            }
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
            if (aVarC == null) {
                q5Var.a(null, null);
                return;
            }
            int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
            int iOptInt2 = jSONObject.optInt("uiarea");
            int iOptInt3 = jSONObject.optInt("notice_id");
            int iOptInt4 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
            boolean z16 = jSONObject.optInt("ignoreNetwork", 0) == 1;
            boolean z17 = jSONObject.optInt("showDialog", 0) == 1;
            aVarC.field_scene = iOptInt;
            aVarC.field_uiarea = iOptInt2;
            aVarC.field_noticeId = iOptInt3;
            aVarC.field_ssid = iOptInt4;
            aVarC.field_downloadInWifi = false;
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
            ((gx.c2) ((hx.a2) bv4.n0.c(hx.a2.class))).aa(context, jOptLong, z16, z17, new x2(this, q5Var));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiPauseDownloadTask", "paras data error: " + e16.getMessage(), null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
