package w71;

import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public class r {

    /* renamed from: a */
    public int f389520a;

    /* renamed from: b */
    public float f389521b;

    /* renamed from: c */
    public float f389522c;

    public r(int i16, float f16, float f17) {
        this.f389520a = i16;
        this.f389521b = f16;
        this.f389522c = f17;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(d4.COL_ID, this.f389520a);
            jSONObject.put("x", this.f389521b / z.f());
            jSONObject.put("y", this.f389522c / z.f());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public String toString() {
        return a().toString();
    }
}
