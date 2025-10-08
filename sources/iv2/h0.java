package iv2;

import android.content.Context;
import com.tencent.mm.plugin.downloader.model.j1;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gx.c2;
import gx.p1;
import gx.r1;
import gx.v1;
import hx.a2;
import hx.q1;
import hx.t1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h0 extends com.tencent.mm.plugin.lite.api.p {
    public static void y(h0 h0Var, String str, JSONObject jSONObject, ns1.c cVar) {
        if (str != null) {
            h0Var.f134947f.a(str);
            return;
        }
        if (jSONObject != null) {
            h0Var.getClass();
            if (jSONObject.optBoolean("show_wifi_download_btn", false)) {
                if (jSONObject.optInt("reserve_for_wifi", 0) == 1) {
                    ((r1) ((t1) bv4.n0.c(t1.class))).getClass();
                    ns1.b.c(12, cVar);
                }
                jSONObject.remove("show_wifi_download_btn");
            }
        }
        h0Var.f134947f.d(jSONObject, false);
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        long jOptLong = jSONObject.optLong("download_id");
        if (jOptLong <= 0) {
            m2.e("LiteAppJsApiResumeDownloadTask", "fail, invalid downloadId = " + jOptLong, null);
            this.f134947f.a("invalid_downloadid");
            return;
        }
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        int iOptInt2 = jSONObject.optInt("uiarea");
        int iOptInt3 = jSONObject.optInt("notice_id");
        int iOptInt4 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
        int iOptInt5 = jSONObject.optInt("download_type", 1);
        boolean z17 = jSONObject.optInt("ignoreNetwork", 0) == 1;
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
        aVarC.field_scene = iOptInt;
        aVarC.field_uiarea = iOptInt2;
        aVarC.field_noticeId = iOptInt3;
        aVarC.field_ssid = iOptInt4;
        aVarC.field_downloadType = iOptInt5;
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
        ns1.c cVar = new ns1.c();
        cVar.a(aVarC);
        cVar.f314013j = 0L;
        ((r1) ((t1) bv4.n0.c(t1.class))).getClass();
        ns1.b.c(10, cVar);
        boolean zOptBoolean = jSONObject.optBoolean("use_downloader_widget", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("download_in_wifi", false);
        Context context = a3.f181960a;
        if (zOptBoolean) {
            a2 a2Var = (a2) bv4.n0.c(a2.class);
            Context contextC = c();
            g0 g0Var = new g0(this, cVar);
            ((c2) a2Var).getClass();
            j1.f(contextC, jOptLong, zOptBoolean2, z17, true, g0Var);
            return;
        }
        if (!w4.y(context)) {
            a2 a2Var2 = (a2) bv4.n0.c(a2.class);
            Context contextC2 = c();
            f0 f0Var = new f0(this, cVar);
            ((c2) a2Var2).getClass();
            j1.h(contextC2, jOptLong, z17, f0Var);
            return;
        }
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
        os1.a aVarC2 = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
        if (aVarC2 != null && aVarC2.field_fromDownloadApp) {
            aVarC2.field_fromDownloadApp = false;
            aVarC2.field_showNotification = true;
            ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC2);
        }
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        if (r0.i().w(jOptLong)) {
            this.f134947f.b();
        } else {
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
