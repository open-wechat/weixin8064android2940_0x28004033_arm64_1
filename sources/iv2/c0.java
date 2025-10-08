package iv2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gx.c2;
import gx.p1;
import hx.a2;
import hx.q1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class c0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        long jOptLong = jSONObject.optLong("download_id");
        if (jOptLong <= 0) {
            m2.e("LiteAppJsApiPauseDownloadTask", "fail, invalid downloadId = " + jOptLong, null);
            this.f134947f.a("invalid_downloadid");
            return;
        }
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
        os1.a aVarC = com.tencent.mm.plugin.downloader.model.m0.c(jOptLong);
        if (aVarC == null) {
            this.f134947f.b();
            return;
        }
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
        int iOptInt2 = jSONObject.optInt("uiarea");
        int iOptInt3 = jSONObject.optInt("notice_id");
        int iOptInt4 = jSONObject.optInt(TPDownloadProxyEnum.USER_SSID);
        boolean z17 = jSONObject.optInt("ignoreNetwork", 0) == 1;
        boolean z18 = jSONObject.optInt("showDialog", 0) == 1;
        aVarC.field_scene = iOptInt;
        aVarC.field_uiarea = iOptInt2;
        aVarC.field_noticeId = iOptInt3;
        aVarC.field_ssid = iOptInt4;
        aVarC.field_downloadInWifi = false;
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
        com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
        ((c2) ((a2) bv4.n0.c(a2.class))).aa(c(), jOptLong, z17, z18, new b0(this));
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
