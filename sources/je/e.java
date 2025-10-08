package je;

import java.util.Iterator;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;
import ph5.c0;
import ph5.u0;

/* loaded from: classes8.dex */
public abstract class e {
    public static final JSONObject a(JSONObject jSONObject) {
        o.g(jSONObject, "<this>");
        String[] strArr = new String[jSONObject.length()];
        Iterator<String> itKeys = jSONObject.keys();
        o.f(itKeys, "keys(...)");
        int i16 = 0;
        while (itKeys.hasNext()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            u0 u0Var = new u0(i16, itKeys.next());
            strArr[u0Var.f327446a] = (String) u0Var.f327447b;
            i16 = i17;
        }
        return new JSONObject(jSONObject, strArr);
    }

    public static final void b(JSONArray jSONArray, di5.l block) {
        o.g(jSONArray, "<this>");
        o.g(block, "block");
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            block.invoke(jSONArray.get(i16));
        }
    }
}
