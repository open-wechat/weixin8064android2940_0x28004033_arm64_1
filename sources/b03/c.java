package b03;

import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import s00.x0;

/* loaded from: classes.dex */
public class c extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        if (jSONObject == null) {
            this.f134947f.a("data is null");
            return;
        }
        HashMap map = new HashMap();
        try {
            String strOptString = jSONObject.optString("encryptedId");
            String strOptString2 = jSONObject.optString("nonceId");
            String strOptString3 = jSONObject.optString("requestId");
            ((v4) ((x0) n0.c(x0.class))).Fe(strOptString, strOptString2, null, new b(this, map, strOptString3), null);
        } catch (Exception e16) {
            m2.n("LiteAppJsApiGetFinderLivePreviewMicCover", e16, "getFinderLivePreviewMicCover fail", new Object[0]);
            this.f134947f.a("Invalid input parameters");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
