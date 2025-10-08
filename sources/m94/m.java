package m94;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import h94.b0;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/m;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class m extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiSearchDataHasResult", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            try {
                int iOptInt = jSONObject.optInt("tagId", 0);
                int iOptInt2 = jSONObject.optInt("resultCount", 0);
                if (b0.l(iOptInt)) {
                    if (iOptInt2 > 0) {
                        j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 1);
                    } else {
                        j1.u().d().x(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 0);
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("retCode", "0");
                this.f134947f.d(jSONObject2, false);
            } catch (Exception unused) {
                this.f134947f.a("Error");
            }
        }
    }
}
