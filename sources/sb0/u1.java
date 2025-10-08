package sb0;

import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class u1 implements i40.a0 {

    /* renamed from: a */
    public final /* synthetic */ w1 f354381a;

    public u1(w1 w1Var) {
        this.f354381a = w1Var;
    }

    @Override // i40.a0
    public void onStoreSendResult(String str, int i16, String str2, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", str == null ? "" : str);
        jSONObject.put("type", str2 == null ? "type" : str2);
        jSONObject.put("result", obj);
        jSONObject.put("err_code", 0);
        jSONObject.put("err_msg", "callLiteApp:ok");
        ah0.v.V(new r1(this.f354381a, jSONObject));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onStoreSendResult, callbackId: " + i16 + ", appId: " + str + ", type: " + str2 + ", result: " + obj, null);
    }

    @Override // i40.a0
    public void onStoreSetData(String str, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", str == null ? "" : str);
        JSONArray jSONArray = new JSONArray();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(str2, value);
                jSONArray.put(jSONObject2);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("err_code", 0);
        jSONObject3.put("err_msg", "onLiteAppSetData:ok");
        jSONObject3.put(oa.b.SOURCE, jSONObject);
        jSONObject3.put("changes", jSONArray);
        String string = jSONObject3.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (string.length() > 102400) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onSetData error, dataSize: " + string.length(), null);
            jSONObject3.put("err_code", -2);
            jSONObject3.put("err_msg", "onLiteAppSetData:fail,data is too large!");
            jSONObject3.put("changes", new JSONArray());
        }
        ah0.v.V(new t1(this.f354381a, jSONObject3));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.ServiceWorkerFeatureService", "onStoreSetData, appId: " + str + ", result: " + string, null);
    }
}
