package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class t1 extends r5 {
    @Override // zc.c
    public String b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.NAME;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiInstallDownloadTask", "invokeInOwn", null);
        try {
            JSONObject jSONObject = new JSONObject(str);
            long jOptLong = jSONObject.optLong("download_id");
            if (jOptLong <= 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiInstallDownloadTask", "data is null", null);
                q5Var.a("fail_invalid_data", null);
                return;
            }
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            FileDownloadTaskInfo fileDownloadTaskInfoP = com.tencent.mm.plugin.downloader.model.r0.i().p(jOptLong);
            int i16 = fileDownloadTaskInfoP.f91602f;
            if (i16 == -1) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiInstallDownloadTask", "installDownloadTask fail, apilevel not supported", null);
                q5Var.a("fail", null);
                return;
            }
            if (i16 != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiInstallDownloadTask", "installDownloadTask fail, invalid status = " + fileDownloadTaskInfoP.f91602f, null);
                q5Var.a("fail", null);
                return;
            }
            ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
            os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
            if (aVarC != null) {
                int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
                int iOptInt2 = jSONObject.optInt("uiarea");
                int iOptInt3 = jSONObject.optInt("notice_id");
                int iOptInt4 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
                aVarC.field_scene = iOptInt;
                aVarC.field_uiarea = iOptInt2;
                aVarC.field_noticeId = iOptInt3;
                aVarC.field_ssid = iOptInt4;
                ((gx.p1) ((hx.q1) bv4.n0.c(hx.q1.class))).getClass();
                com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
            }
            hx.f1 f1Var = (hx.f1) bv4.n0.c(hx.f1.class);
            long j16 = fileDownloadTaskInfoP.f91600d;
            s1 s1Var = new s1(this, q5Var);
            ((gx.a) f1Var).getClass();
            rs1.l.a(j16, false, s1Var);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiInstallDownloadTask", "paras data error: " + e16.getMessage(), null);
            q5Var.a("fail", null);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
    }
}
