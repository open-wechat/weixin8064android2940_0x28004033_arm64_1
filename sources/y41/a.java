package y41;

import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.pe;
import com.tencent.mm.plugin.appbrand.jsapi.re;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import java.util.Map;
import oh5.n;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a extends f {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getInvokeCost";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        JSONObject jSONObject2;
        if (lVar == null) {
            return;
        }
        re invokeCostManager = lVar.getInvokeCostManager();
        if (invokeCostManager != null) {
            synchronized (invokeCostManager) {
                jSONObject2 = new JSONObject();
                for (Map.Entry entry : ((Map) ((n) invokeCostManager.f77984a).getValue()).entrySet()) {
                    String str = (String) entry.getKey();
                    pe peVar = (pe) entry.getValue();
                    long j16 = peVar.f77823b / peVar.f77822a;
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(peVar.f77822a);
                    jSONArray.put(j16);
                    jSONObject2.put(str, jSONArray);
                }
            }
        } else {
            jSONObject2 = new JSONObject();
        }
        re invokeCostManager2 = lVar.getInvokeCostManager();
        if (invokeCostManager2 != null) {
            synchronized (invokeCostManager2) {
                ((Map) ((n) invokeCostManager2.f77984a).getValue()).clear();
            }
        }
        m2.j("MicroMsg.JsApiGetInvokeCost", "invoke env:" + lVar + " data:" + jSONObject + " result:" + jSONObject2, null);
        HashMap map = new HashMap(1);
        map.put("data", jSONObject2);
        String str2 = z.f182616a;
        map.put("errno", 0);
        lVar.a(i16, t("ok", map));
    }
}
