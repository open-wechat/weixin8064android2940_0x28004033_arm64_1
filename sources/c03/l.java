package c03;

import bv4.n0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import cw2.m0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class l extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppJsApiStartGameLifeConversation", "Invoke startGameLifeConversation", null);
        if (jSONObject == null) {
            this.f134947f.a("fail: data is null");
            return;
        }
        String strOptString = jSONObject.optString("fromUserName");
        String strOptString2 = jSONObject.optString("toUserName");
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        String strOptString3 = jSONObject.optString("ext_info");
        m2.j("LiteAppJsApiStartGameLifeConversation", "fromUserName:[%s] toUserName:[%s], scene:[%d], extInfo:[%s]", strOptString, strOptString2, Integer.valueOf(iOptInt), strOptString3);
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            this.f134947f.a("invalid_params");
            return;
        }
        com.tencent.mm.protobuf.g gVar = x8.K0(strOptString3) ? null : new com.tencent.mm.protobuf.g(strOptString3.getBytes());
        ((m0) ((cw2.k) n0.c(cw2.k.class))).fa(a3.f181960a, strOptString, strOptString2, iOptInt, gVar, null);
        this.f134947f.b();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
