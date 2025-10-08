package ii4;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class a {
    public static final void a(JSONObject jSONObject, p action) {
        o.g(jSONObject, "<this>");
        o.g(action, "action");
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
            if (jSONObjectOptJSONObject != null) {
                o.d(next);
                action.invoke(next, jSONObjectOptJSONObject);
            }
        }
    }

    public static final Integer b(JSONObject jSONObject, String key) {
        o.g(jSONObject, "<this>");
        o.g(key, "key");
        if (jSONObject.has(key)) {
            return Integer.valueOf(jSONObject.optInt(key));
        }
        return null;
    }

    public static final Long c(JSONObject jSONObject, String key) {
        o.g(jSONObject, "<this>");
        o.g(key, "key");
        if (jSONObject.has(key)) {
            return Long.valueOf(jSONObject.optLong(key));
        }
        return null;
    }

    public static final String d(JSONObject jSONObject, String key) {
        o.g(jSONObject, "<this>");
        o.g(key, "key");
        if (jSONObject.has(key)) {
            return jSONObject.optString(key);
        }
        return null;
    }

    public static final JSONArray e(String str) {
        o.g(str, "<this>");
        try {
            return new JSONArray(str);
        } catch (JSONException e16) {
            m2.e("String.toJSONArray", "error", e16);
            return null;
        }
    }

    public static final JSONObject f(String str) {
        o.g(str, "<this>");
        try {
            return new JSONObject(str);
        } catch (JSONException e16) {
            m2.e("String.toJSONObject", "error", e16);
            return null;
        }
    }

    public static final List g(JSONArray jSONArray) {
        o.g(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            if (jSONObjectOptJSONObject != null) {
                arrayList.add(jSONObjectOptJSONObject);
            }
        }
        return arrayList;
    }
}
