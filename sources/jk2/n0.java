package jk2;

import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class n0 {
    public static final String a(JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.o.f(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.opt(next) == null) {
                jSONObject.remove(next);
            }
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
