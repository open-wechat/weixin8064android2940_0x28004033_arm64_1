package ik4;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h0 {
    public h0(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String eventId, Map map) throws JSONException {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("__msg_type", "event");
            jSONObject.put("__event_id", eventId);
            if (map != null) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    try {
                        jSONObject2.put((String) entry.getKey(), entry.getValue());
                    } catch (Exception unused) {
                    }
                }
                jSONObject.put("__params", jSONObject2);
            }
        } catch (Exception unused2) {
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
