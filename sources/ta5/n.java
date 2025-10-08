package ta5;

import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class n {
    public static final JSONArray a(JSONObject jSONObject, String key) throws JSONException {
        o.g(jSONObject, "<this>");
        o.g(key, "key");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(key);
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayPut = new JSONArray().put(jSONObjectOptJSONObject);
            o.f(jSONArrayPut, "put(...)");
            return jSONArrayPut;
        }
        JSONArray jSONArray = jSONObject.getJSONArray(key);
        o.f(jSONArray, "getJSONArray(...)");
        return jSONArray;
    }
}
