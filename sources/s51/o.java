package s51;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1411;
    public static final String NAME = "listenLoadSubPackageTaskStateChange";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        t8 t8Var = (t8) lVar;
        if (t8Var == null) {
            m2.e("MicroMsg.JsApiCreateLoadSubPackageTask", "JsApiListenLoadSubPackageTaskStateChange get the env,but the env is null", null);
            return;
        }
        t tVar = (t) t8Var.m(t.class);
        if (tVar == null) {
            tVar = new t(t8Var);
            if (!tVar.f351934e) {
                m2.j("MicroMsg.JsApiCreateLoadSubPackageTask", "JsApiListenLoadSubPackageTaskStateChange not support listen task state change", null);
                str = TextUtils.isEmpty(null) ? "fail:jsapi not supported" : null;
                str2 = str != null ? str : "";
                String str3 = z.f182616a;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("errno", 100);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                t8Var.a(i16, u(str2, jSONObject2));
                return;
            }
            t8Var.o(tVar);
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("states");
        if (jSONArrayOptJSONArray != null) {
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i17));
            }
        }
        m2.j("MicroMsg.JsApiCreateLoadSubPackageTask", "allowed statesList:" + arrayList, null);
        HashSet hashSet = new HashSet();
        tVar.f351933d = hashSet;
        hashSet.addAll(arrayList);
        str = TextUtils.isEmpty(null) ? "ok" : null;
        str2 = str != null ? str : "";
        String str4 = z.f182616a;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("errno", 0);
        } catch (Exception e17) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
        }
        t8Var.a(i16, u(str2, jSONObject3));
    }
}
