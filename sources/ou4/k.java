package ou4;

import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class k extends a {

    /* renamed from: a */
    public double[] f322579a = new double[0];

    /* renamed from: b */
    public double[] f322580b = new double[0];

    /* renamed from: c */
    public double[] f322581c = new double[0];

    /* renamed from: d */
    public double[] f322582d = new double[0];

    @Override // ou4.a
    public a a(JSONObject jsonObj) {
        o.g(jsonObj, "jsonObj");
        JSONArray jSONArrayOptJSONArray = jsonObj.optJSONArray("trans_0");
        this.f322579a = jSONArrayOptJSONArray != null ? b.a(jSONArrayOptJSONArray) : this.f322579a;
        JSONArray jSONArrayOptJSONArray2 = jsonObj.optJSONArray("trans_1");
        this.f322580b = jSONArrayOptJSONArray2 != null ? b.a(jSONArrayOptJSONArray2) : this.f322580b;
        JSONArray jSONArrayOptJSONArray3 = jsonObj.optJSONArray("trans_2");
        this.f322581c = jSONArrayOptJSONArray3 != null ? b.a(jSONArrayOptJSONArray3) : this.f322581c;
        JSONArray jSONArrayOptJSONArray4 = jsonObj.optJSONArray("trans_3");
        this.f322582d = jSONArrayOptJSONArray4 != null ? b.a(jSONArrayOptJSONArray4) : this.f322582d;
        return this;
    }

    @Override // ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trans_0", b.b(this.f322579a));
        jSONObject.put("trans_1", b.b(this.f322580b));
        jSONObject.put("trans_2", b.b(this.f322581c));
        jSONObject.put("trans_3", b.b(this.f322582d));
        return jSONObject;
    }
}
