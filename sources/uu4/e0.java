package uu4;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    public String f376122a;

    /* renamed from: b, reason: collision with root package name */
    public int f376123b;

    /* renamed from: c, reason: collision with root package name */
    public long f376124c;

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", this.f376122a);
            jSONObject.put("use_count", this.f376123b);
            jSONObject.put("last_time", this.f376124c);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
