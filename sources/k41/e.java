package k41;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public String f286125a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f286126b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f286127c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f286128d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f286129e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f286130f;

    /* renamed from: g, reason: collision with root package name */
    public int f286131g;

    /* renamed from: h, reason: collision with root package name */
    public JSONObject f286132h;

    public JSONObject a() throws JSONException {
        if (this.f286132h == null) {
            JSONObject jSONObject = new JSONObject();
            this.f286132h = jSONObject;
            jSONObject.put("uuid", this.f286125a);
            this.f286132h.put("handle", this.f286131g);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("read", this.f286126b);
            jSONObject2.put("write", this.f286127c || this.f286128d);
            jSONObject2.put("notify", this.f286129e);
            jSONObject2.put("indicate", this.f286130f);
            jSONObject2.put("writeNoResponse", this.f286128d);
            jSONObject2.put("writeDefault", this.f286127c);
            this.f286132h.put("properties", jSONObject2);
        }
        return this.f286132h;
    }
}
