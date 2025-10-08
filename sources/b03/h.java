package b03;

import b32.a1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes.dex */
public class h extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("action", "openFinderFeed");
            jSONObject3.put("feedID", jSONObject.optString("feedId"));
            jSONObject3.put("nonceID", jSONObject.optString("nonceId"));
            jSONObject3.put("notGetReleatedList", jSONObject.optInt("notGetReleatedList"));
            jSONObject3.put("shareScene", jSONObject.optInt("shareScene"));
            jSONObject3.put("sessionId", jSONObject.optString(""));
            jSONObject3.put("requestScene", jSONObject.optInt("requestScene", 3));
            jSONObject3.put("reportExtraInfo", jSONObject.optString("reportExtraInfo"));
            jSONObject3.put("commentScene", jSONObject.optInt("commentScene"));
            jSONObject3.put("userName", jSONObject.optString("finderUserName"));
            jSONObject2.put("extInfo", jSONObject3);
            ((f5) n0.c(f5.class)).getClass();
            a1.f11528a.B(a3.f181960a, jSONObject2.toString(), null, null);
            this.f134947f.b();
        } catch (JSONException e16) {
            m2.n("LiteAppJsApiOpenChannelsActivity", e16, "", new Object[0]);
            this.f134947f.a("fail");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
