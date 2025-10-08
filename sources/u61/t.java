package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;
import p31.q0;

/* loaded from: classes6.dex */
public class t extends k {
    public static final int CTRL_INDEX = 687;
    public static final String NAME = "operateMediaTrack";

    @Override // u61.k
    public void F(c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", "hy: %s %s", NAME, jSONObject.toString());
        String strOptString = jSONObject.optString("operationType");
        if (strOptString.equalsIgnoreCase("get")) {
            String strOptString2 = jSONObject.optString(oa.b.SOURCE);
            if (x8.K0(strOptString2)) {
                c0Var.a(i16, o(String.format("fail: parmas error %s", jSONObject.toString())));
                return;
            }
            try {
                if (strOptString2.startsWith("wxfile://")) {
                    jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, c0Var.I0().Z().getAbsoluteFile(strOptString2, false).o());
                } else {
                    jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, strOptString2);
                }
                q0 q0VarE = E(c0Var);
                q0VarE.f324046a.postToWorker(new p31.l(q0VarE, jSONObject, new p(this, c0Var, i16)));
                return;
            } catch (JSONException e16) {
                m2.n("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", e16, "getMediaTrack fail, JSONException", new Object[0]);
                c0Var.a(i16, o(String.format("fail: error %s", e16.getMessage())));
                return;
            } catch (Exception e17) {
                m2.n("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", e17, "getMediaTrack fail, Exception", new Object[0]);
                c0Var.a(i16, o(String.format("fail: error %s", e17.getMessage())));
                return;
            }
        }
        if (strOptString.equalsIgnoreCase("create")) {
            q0 q0VarE2 = E(c0Var);
            q0VarE2.f324046a.postToWorker(new p31.n(q0VarE2, jSONObject, new q(this, c0Var, i16)));
            return;
        }
        if (strOptString.equalsIgnoreCase("update")) {
            try {
                q0 q0VarE3 = E(c0Var);
                q0VarE3.f324046a.postToWorker(new p31.p(q0VarE3, jSONObject, new r(this, c0Var, i16)));
                return;
            } catch (Exception e18) {
                c0Var.a(i16, o(String.format("fail: error %s", e18.getMessage())));
                return;
            }
        }
        if (!strOptString.equalsIgnoreCase("remove")) {
            m2.e("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaTrack", "hy: invalid operate type: %s", strOptString);
            c0Var.a(i16, o(String.format("fail: not valid operate type: %s", strOptString)));
        } else {
            q0 q0VarE4 = E(c0Var);
            q0VarE4.f324046a.postToWorker(new p31.r(q0VarE4, jSONObject, new s(this, c0Var, i16)));
        }
    }
}
