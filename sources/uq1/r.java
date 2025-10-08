package uq1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f374825a = new r();

    public final Map a(JSONObject jSONObject) {
        Object objOpt;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject == null) {
            return linkedHashMap;
        }
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String str = next instanceof String ? next : null;
            if (str != null && (objOpt = jSONObject.opt(str)) != null) {
                if (objOpt instanceof String) {
                    try {
                        linkedHashMap.put(str, a(new JSONObject((String) objOpt)));
                    } catch (Exception unused) {
                        linkedHashMap.put(str, objOpt);
                    }
                } else if (objOpt instanceof Number) {
                    linkedHashMap.put(str, objOpt);
                } else if (objOpt instanceof JSONArray) {
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArray = (JSONArray) objOpt;
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        arrayList.add(a(jSONArray.getJSONObject(i16)));
                    }
                    linkedHashMap.put(str, arrayList);
                } else if (objOpt instanceof JSONObject) {
                    linkedHashMap.put(str, a((JSONObject) objOpt));
                } else {
                    linkedHashMap.put(str, objOpt.toString());
                }
            }
        }
        return linkedHashMap;
    }
}
