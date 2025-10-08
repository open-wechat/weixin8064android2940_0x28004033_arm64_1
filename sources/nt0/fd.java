package nt0;

import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class fd implements dd {
    @Override // nt0.dd
    public void a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(jSONObject.optString(next), next);
        }
        gd.f314239a = map;
    }
}
