package ou4;

import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class e extends a {

    /* renamed from: a */
    public int f322553a;

    /* renamed from: d */
    public int f322556d;

    /* renamed from: e */
    public boolean f322557e;

    /* renamed from: b */
    public int f322554b = -1;

    /* renamed from: c */
    public int f322555c = -1;

    /* renamed from: f */
    public double[] f322558f = new double[0];

    @Override // ou4.a
    public a a(JSONObject jsonObj) {
        o.g(jsonObj, "jsonObj");
        this.f322553a = jsonObj.optInt("len");
        this.f322554b = jsonObj.optInt("active", this.f322554b);
        this.f322555c = jsonObj.optInt("segtype", this.f322555c);
        this.f322556d = jsonObj.optInt("pendant_type", this.f322556d);
        this.f322557e = jsonObj.optBoolean("adjust", this.f322557e);
        JSONArray jSONArrayOptJSONArray = jsonObj.optJSONArray("pos");
        this.f322558f = jSONArrayOptJSONArray != null ? b.a(jSONArrayOptJSONArray) : this.f322558f;
        return this;
    }

    @Override // ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("len", this.f322553a);
        jSONObject.put("active", this.f322554b);
        if (this.f322555c >= 0 || this.f322556d == 2) {
            jSONObject.put("segtype", 0);
        }
        double[] dArr = this.f322558f;
        if (!(dArr.length == 0)) {
            jSONObject.put("pos", b.b(dArr));
        }
        int i16 = this.f322556d;
        if (i16 == 1 || i16 == 2) {
            jSONObject.put("adjust", true);
        }
        return jSONObject;
    }
}
