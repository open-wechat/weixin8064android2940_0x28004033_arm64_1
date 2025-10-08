package iv2;

import android.content.Context;
import com.tencent.mm.autogen.events.GameDownloadReport4WebViewEvent;
import com.tencent.mm.plugin.downloader.model.j1;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.downloader.model.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.ne;
import gx.c2;
import gx.r1;
import gx.v1;
import hx.a2;
import hx.t1;
import hx.u1;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes.dex */
public class f extends com.tencent.mm.plugin.lite.api.p {
    public static void y(f fVar, String str, JSONObject jSONObject, ns1.c cVar) {
        if (str != null) {
            fVar.f134947f.a(str);
            return;
        }
        if (jSONObject != null) {
            fVar.getClass();
            if (jSONObject.optBoolean("show_wifi_download_btn", false)) {
                if (jSONObject.optInt("reserve_for_wifi", 0) == 1) {
                    ((r1) ((t1) bv4.n0.c(t1.class))).getClass();
                    ns1.b.c(12, cVar);
                }
                jSONObject.remove("show_wifi_download_btn");
            }
        }
        fVar.f134947f.d(jSONObject, false);
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        long jB;
        String strOptString = jSONObject.optString("task_url");
        long jOptLong = jSONObject.optLong("task_size");
        if (x8.K0(strOptString)) {
            m2.e("LiteAppJsApiAddDownloadTaskStraight", "url is null", null);
            this.f134947f.a("uri is null");
            return;
        }
        ns1.c cVar = new ns1.c(jSONObject.optString("appid"), jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000), jSONObject.optString("extInfo"), jSONObject.optInt("uiarea"), jSONObject.optInt(TPDownloadProxyEnum.USER_SSID), jSONObject.optInt("notice_id"), jSONObject.optInt("download_type", 1));
        ((r1) ((t1) bv4.n0.c(t1.class))).getClass();
        ns1.b.c(9, cVar);
        jSONObject.optString("currentUrl");
        if (jSONObject.optBoolean("use_downloader_widget", false)) {
            com.tencent.mm.plugin.downloader_app.model.a aVarB = com.tencent.mm.plugin.downloader_app.model.a.b(jSONObject);
            a2 a2Var = (a2) bv4.n0.c(a2.class);
            Context contextC = c();
            e eVar = new e(this, cVar);
            ((c2) a2Var).getClass();
            j1.c(contextC, aVarB, true, eVar);
            return;
        }
        Context context = a3.f181960a;
        if (!w4.s(context)) {
            this.f134947f.a("fail_network_not_connected");
            ((t0) t0.f344539d).B(new a(this, context));
            m2.j("LiteAppJsApiAddDownloadTaskStraight", " fail, network not ready", null);
        } else {
            if (eo.i.b()) {
                if (jOptLong > 0) {
                    ((gx.t1) ((u1) bv4.n0.c(u1.class))).getClass();
                    if (!u0.a(jOptLong)) {
                        ((gx.t1) ((u1) bv4.n0.c(u1.class))).getClass();
                        if (!u0.c(jOptLong)) {
                            this.f134947f.a("has_not_enough_space");
                            ((t0) t0.f344539d).B(new c(this, context));
                            m2.j("LiteAppJsApiAddDownloadTaskStraight", "fail, not enough space, require size = " + jOptLong, null);
                        }
                    }
                }
                if (!(w4.i(context) == 0)) {
                    com.tencent.mm.plugin.downloader_app.model.a aVarB2 = com.tencent.mm.plugin.downloader_app.model.a.b(jSONObject);
                    a2 a2Var2 = (a2) bv4.n0.c(a2.class);
                    Context contextC2 = c();
                    d dVar = new d(this, cVar);
                    ((c2) a2Var2).getClass();
                    j1.j(contextC2, aVarB2, dVar);
                    return;
                }
                GameDownloadReport4WebViewEvent gameDownloadReport4WebViewEvent = new GameDownloadReport4WebViewEvent();
                String strOptString2 = jSONObject.optString("task_name");
                String strOptString3 = jSONObject.optString("task_url");
                String strOptString4 = jSONObject.optString("alternative_url");
                long jOptLong2 = jSONObject.optLong("task_size");
                String strOptString5 = jSONObject.optString("file_md5");
                String strOptString6 = jSONObject.optString("extInfo");
                String strOptString7 = jSONObject.optString("fileType");
                String strOptString8 = jSONObject.optString("appid");
                String strOptString9 = jSONObject.optString("package_name");
                int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
                int iOptInt2 = jSONObject.optInt("downloader_type", 1);
                int iOptInt3 = jSONObject.optInt("download_type", 1);
                int iOptInt4 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
                int iOptInt5 = jSONObject.optInt("uiarea");
                int iOptInt6 = jSONObject.optInt("notice_id");
                ne neVar = gameDownloadReport4WebViewEvent.f51706g;
                neVar.f213664a = strOptString3;
                neVar.f213665b = strOptString5;
                neVar.f213667d = strOptString6;
                neVar.f213666c = strOptString8;
                neVar.f213668e = iOptInt;
                gameDownloadReport4WebViewEvent.e();
                com.tencent.mm.plugin.downloader.model.t0 t0Var = new com.tencent.mm.plugin.downloader.model.t0(null);
                t0Var.f91787a = strOptString3;
                t0Var.f91788b = strOptString4;
                t0Var.f91789c = jOptLong2;
                t0Var.f91790d = strOptString2;
                t0Var.f91791e = strOptString5;
                t0Var.f91793g = strOptString8;
                t0Var.f91794h = strOptString9;
                t0Var.f91795i = true;
                t0Var.f91792f = x8.O(strOptString7, 1);
                t0Var.f91798l = iOptInt;
                t0Var.f91808v = iOptInt3;
                t0Var.f91805s = iOptInt4;
                t0Var.f91807u = iOptInt5;
                t0Var.f91806t = iOptInt6;
                if (iOptInt2 == 1) {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    jB = r0.i().c(t0Var);
                } else {
                    ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                    jB = r0.i().b(t0Var);
                }
                if (jB <= 0) {
                    this.f134947f.a("fail");
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("download_id", jB);
                    this.f134947f.d(jSONObject2, false);
                    return;
                } catch (JSONException unused) {
                    this.f134947f.a("exception");
                    return;
                }
            }
            this.f134947f.a("sdcard_not_ready");
            ((t0) t0.f344539d).B(new b(this, context));
            m2.j("LiteAppJsApiAddDownloadTaskStraight", " fail, sdcard not ready", null);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
