package b03;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public class k extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE));
            jSONObject2.put("tipsWording", jSONObject.optJSONObject("tipsWording"));
            try {
                ((w6) ((f5) n0.c(f5.class))).cb(a3.f181960a, null, jSONObject2.toString(), false, new j(this));
            } catch (Exception e16) {
                this.f134947f.a("fail");
                m2.n("LiteAppJsApiOpenFinderCreateAcctView", e16, "", new Object[0]);
            }
        } catch (JSONException e17) {
            this.f134947f.a("fail");
            m2.n("LiteAppJsApiOpenFinderCreateAcctView", e17, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
