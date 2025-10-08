package f61;

import di5.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class a {
    public static final List a(JSONArray jSONArray, l transform) throws JSONException {
        o.g(jSONArray, "<this>");
        o.g(transform, "transform");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            Object obj = jSONArray.get(i16);
            o.f(obj, "get(...)");
            Object objInvoke = transform.invoke(obj);
            if (objInvoke instanceof JSONObject) {
                objInvoke = b((JSONObject) objInvoke, transform);
            } else if (objInvoke instanceof JSONArray) {
                objInvoke = a((JSONArray) objInvoke, transform);
            }
            arrayList.add(objInvoke);
        }
        return arrayList;
    }

    public static final Map b(JSONObject jSONObject, l transform) throws JSONException {
        o.g(jSONObject, "<this>");
        o.g(transform, "transform");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            o.f(obj, "get(...)");
            Object objInvoke = transform.invoke(obj);
            o.d(next);
            if (objInvoke instanceof JSONObject) {
                objInvoke = b((JSONObject) objInvoke, transform);
            } else if (objInvoke instanceof JSONArray) {
                objInvoke = a((JSONArray) objInvoke, transform);
            }
            map.put(next, objInvoke);
        }
        return map;
    }
}
