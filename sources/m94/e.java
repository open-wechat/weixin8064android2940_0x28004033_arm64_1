package m94;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import kotlin.Metadata;
import nt0.x1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p53.u0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lm94/e;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-topstory_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class e extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("MicroMsg.LiteAppJsApiGetSearchDisplayNameList", jSONObject != null ? jSONObject.toString() : null, null);
        if (jSONObject != null) {
            try {
                JSONArray jSONArray = new JSONArray(jSONObject.optString("data"));
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i16);
                    String string = "";
                    String string2 = jSONObject2.has(d4.COL_ID) ? jSONObject2.getString(d4.COL_ID) : "";
                    if (jSONObject2.has("userName")) {
                        string = jSONObject2.getString("userName");
                    }
                    ((o53.a) ((u0) n0.c(u0.class))).getClass();
                    String strC = x1.c(string);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(d4.COL_ID, string2);
                    jSONObject3.put("userName", string);
                    jSONObject3.put("displayName", strC);
                    jSONArray2.put(jSONObject3);
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("retCode", 0);
                jSONObject4.put("data", jSONArray2.toString());
                this.f134947f.d(jSONObject4, false);
            } catch (Exception e16) {
                m2.n("MicroMsg.LiteAppJsApiGetSearchDisplayNameList", e16, "getSearchDisplayNameList", new Object[0]);
                this.f134947f.a("Error");
            }
        }
    }
}
