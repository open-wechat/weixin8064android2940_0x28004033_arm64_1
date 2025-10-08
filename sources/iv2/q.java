package iv2;

import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gx.p1;
import gx.v1;
import hx.f1;
import hx.q1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class q extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        long jOptLong = jSONObject.optLong("download_id");
        if (jOptLong <= 0) {
            m2.j("LiteAppJsApiInstallDownloadTask", "data is null", null);
            this.f134947f.a("fail_invalid_data");
            return;
        }
        ((v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoP = r0.i().p(jOptLong);
        int i16 = fileDownloadTaskInfoP.f91602f;
        if (i16 == -1) {
            m2.e("LiteAppJsApiInstallDownloadTask", "installDownloadTask fail, apilevel not supported", null);
            this.f134947f.a("fail");
            return;
        }
        if (i16 != 3) {
            m2.e("LiteAppJsApiInstallDownloadTask", "installDownloadTask fail, invalid status = " + fileDownloadTaskInfoP.f91602f, null);
            this.f134947f.a("fail");
            return;
        }
        ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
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
            ((p1) ((q1) bv4.n0.c(q1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.m0.k(aVarC);
        }
        f1 f1Var = (f1) bv4.n0.c(f1.class);
        long j16 = fileDownloadTaskInfoP.f91600d;
        p pVar = new p(this);
        ((gx.a) f1Var).getClass();
        rs1.l.a(j16, false, pVar);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
