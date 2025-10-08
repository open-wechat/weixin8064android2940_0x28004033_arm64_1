package ko3;

import kotlin.jvm.internal.o;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public abstract class j {
    public static final Object a(JSONArray jSONArray, String key) {
        o.g(jSONArray, "<this>");
        o.g(key, "key");
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            if (o.b(jSONArray.get(i16), key)) {
                return jSONArray.remove(i16);
            }
        }
        return null;
    }
}
