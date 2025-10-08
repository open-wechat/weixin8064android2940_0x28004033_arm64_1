package nd4;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class x {
    public static final JSONObject a(JSONObject jSONObject, String str, di5.l lVar) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        lVar.invoke(jSONObject2);
        jSONObject.put(str, jSONObject2.toString());
        return jSONObject;
    }

    public static final float b(long j16, long j17) {
        return fi5.d.b((((j16 * 10.0f) / j17) * 100) * 20.0f) / 20.0f;
    }
}
