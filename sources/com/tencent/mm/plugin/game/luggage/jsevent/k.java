package com.tencent.mm.plugin.game.luggage.jsevent;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gx.p1;
import hx.k1;
import hx.q1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class k implements k1 {
    @Override // hx.k1
    public void P(int i16, long j16) throws JSONException {
        n nVar = o.f131383a;
        try {
            switch (i16) {
                case 1:
                    ((p1) ((q1) n0.c(q1.class))).getClass();
                    os1.a aVarC = m0.c(j16);
                    if (aVarC != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("appid", aVarC.field_appId);
                        jSONObject.put("download_id", aVarC.field_downloadId);
                        jSONObject.put("state", "download_start");
                        Bundle bundle = new Bundle();
                        bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
                        bundle.putString("data", jSONObject.toString());
                        ((z30.k) ((j0) n0.c(j0.class))).getClass();
                        ToolsProcessIPCService.a(bundle, mj4.a.class, null);
                        nVar.a(bundle);
                        break;
                    }
                    break;
                case 2:
                    ((p1) ((q1) n0.c(q1.class))).getClass();
                    os1.a aVarC2 = m0.c(j16);
                    if (aVarC2 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("appid", aVarC2.field_appId);
                        jSONObject2.put("download_id", aVarC2.field_downloadId);
                        if (aVarC2.field_fromDownloadApp && aVarC2.field_downloadInWifi && !w4.y(a3.f181960a)) {
                            jSONObject2.put("state", "download_wait_for_wifi");
                        } else {
                            jSONObject2.put("state", "download_pause");
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
                        bundle2.putString("data", jSONObject2.toString());
                        ((z30.k) ((j0) n0.c(j0.class))).getClass();
                        ToolsProcessIPCService.a(bundle2, mj4.a.class, null);
                        nVar.a(bundle2);
                        break;
                    }
                    break;
                case 3:
                    ((p1) ((q1) n0.c(q1.class))).getClass();
                    os1.a aVarC3 = m0.c(j16);
                    if (aVarC3 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("appid", aVarC3.field_appId);
                        jSONObject3.put("download_id", aVarC3.field_downloadId);
                        jSONObject3.put("state", "download_succ");
                        Bundle bundle3 = new Bundle();
                        bundle3.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
                        bundle3.putString("data", jSONObject3.toString());
                        ((z30.k) ((j0) n0.c(j0.class))).getClass();
                        ToolsProcessIPCService.a(bundle3, mj4.a.class, null);
                        nVar.a(bundle3);
                        break;
                    }
                    break;
                case 4:
                    ((p1) ((q1) n0.c(q1.class))).getClass();
                    os1.a aVarC4 = m0.c(j16);
                    if (aVarC4 != null) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("appid", aVarC4.field_appId);
                        jSONObject4.put("download_id", aVarC4.field_downloadId);
                        jSONObject4.put("state", "download_removed");
                        Bundle bundle4 = new Bundle();
                        bundle4.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
                        bundle4.putString("data", jSONObject4.toString());
                        ((z30.k) ((j0) n0.c(j0.class))).getClass();
                        ToolsProcessIPCService.a(bundle4, mj4.a.class, null);
                        nVar.a(bundle4);
                        break;
                    }
                    break;
                case 5:
                    ((p1) ((q1) n0.c(q1.class))).getClass();
                    os1.a aVarC5 = m0.c(j16);
                    if (aVarC5 != null) {
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("appid", aVarC5.field_appId);
                        jSONObject5.put("download_id", aVarC5.field_downloadId);
                        jSONObject5.put("state", "download_fail");
                        Bundle bundle5 = new Bundle();
                        bundle5.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
                        bundle5.putString("data", jSONObject5.toString());
                        ((z30.k) ((j0) n0.c(j0.class))).getClass();
                        ToolsProcessIPCService.a(bundle5, mj4.a.class, null);
                        nVar.a(bundle5);
                        break;
                    }
                    break;
                case 6:
                    ((p1) ((q1) n0.c(q1.class))).getClass();
                    os1.a aVarC6 = m0.c(j16);
                    if (aVarC6 != null) {
                        long j17 = aVarC6.field_totalSize;
                        if (j17 != 0) {
                            long j18 = aVarC6.field_downloadedSize;
                            int i17 = (int) ((j18 / j17) * 100.0d);
                            float f16 = (j18 / j17) * 100.0f;
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("appid", aVarC6.field_appId);
                            jSONObject6.put("download_id", aVarC6.field_downloadId);
                            jSONObject6.put("progress", i17);
                            jSONObject6.put("progress_float", f16);
                            Bundle bundle6 = new Bundle();
                            bundle6.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:progress_change");
                            bundle6.putString("data", jSONObject6.toString());
                            ((z30.k) ((j0) n0.c(j0.class))).getClass();
                            ToolsProcessIPCService.a(bundle6, mj4.a.class, null);
                            nVar.a(bundle6);
                            break;
                        }
                    }
                    m2.s("MicroMsg.JsDownloadEventDispatch", "loadDownloadProgress failed", null);
                    break;
                case 7:
                    ((p1) ((q1) n0.c(q1.class))).getClass();
                    os1.a aVarC7 = m0.c(j16);
                    if (aVarC7 != null) {
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("appid", aVarC7.field_appId);
                        jSONObject7.put("download_id", aVarC7.field_downloadId);
                        jSONObject7.put("state", "download_resumed");
                        Bundle bundle7 = new Bundle();
                        bundle7.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "wxdownload:state_change");
                        bundle7.putString("data", jSONObject7.toString());
                        ((z30.k) ((j0) n0.c(j0.class))).getClass();
                        ToolsProcessIPCService.a(bundle7, mj4.a.class, null);
                        nVar.a(bundle7);
                        break;
                    }
                    break;
            }
        } catch (JSONException unused) {
        }
    }
}
