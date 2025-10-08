package u61;

import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import org.json.JSONException;
import org.json.JSONObject;
import p31.q0;
import p31.v;

/* loaded from: classes6.dex */
public class o extends k {
    public static final int CTRL_INDEX = 686;
    public static final String NAME = "operateMediaContainer";

    @Override // u61.k
    public void F(c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        m2.j("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaContainer", "hy: %s %s", NAME, jSONObject.toString());
        String strOptString = jSONObject.optString("operationType");
        if (strOptString.equalsIgnoreCase("create")) {
            q0 q0VarE = E(c0Var);
            l lVar = new l(this, c0Var, i16);
            q0VarE.getClass();
            m2.j("MicroMsg.GameRecorderMgr", "hy: trigger createMediaContainer", null);
            q0VarE.f324046a.postToWorker(new p31.j(q0VarE, jSONObject, lVar));
            return;
        }
        if (!strOptString.equalsIgnoreCase(AssetExtension.SCENE_EXPORT)) {
            if (!strOptString.equalsIgnoreCase("remove")) {
                m2.e("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaContainer", "hy: invalid operate type: %s", strOptString);
                c0Var.a(i16, o(String.format("fail: not valid operate type: %s", strOptString)));
                return;
            } else {
                q0 q0VarE2 = E(c0Var);
                q0VarE2.f324046a.postToWorker(new v(q0VarE2, jSONObject, new n(this, c0Var, i16)));
                return;
            }
        }
        int iOptInt = jSONObject.optInt("containerId");
        String strOptString2 = jSONObject.optString("mimeType");
        if (x8.K0(strOptString2)) {
            c0Var.a(i16, o(String.format("fail: parmas error %s", jSONObject.toString())));
            return;
        }
        String str = "export_" + iOptInt + "_" + System.currentTimeMillis() + "." + strOptString2;
        j jVarC = C(c0Var, str, true);
        if (jVarC != null) {
            String str2 = jVarC.f370238a;
            if (!x8.K0(str2) && !x8.K0(jVarC.f370239b)) {
                try {
                    jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str2);
                    q0 q0VarE3 = E(c0Var);
                    q0VarE3.f324046a.postToWorker(new p31.t(q0VarE3, jSONObject, new m(this, jVarC, c0Var, strOptString2, i16, str)));
                    return;
                } catch (JSONException e16) {
                    c0Var.a(i16, o(String.format("fail: error %s", e16.getMessage())));
                    return;
                } catch (Exception e17) {
                    c0Var.a(i16, o(String.format("fail: error %s", e17.getMessage())));
                    return;
                }
            }
        }
        m2.e("MicroMsg.GameRecord.JsApiScreenRecorderOperateMediaContainer", "hy: %s, alloc file failed", NAME);
        c0Var.a(i16, o(String.format("fail: internal create file failed", new Object[0])));
    }
}
