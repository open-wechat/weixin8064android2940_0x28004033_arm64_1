package mb4;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class f extends ou4.a {

    /* renamed from: a, reason: collision with root package name */
    public int f303770a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f303771b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f303772c = new ArrayList();

    @Override // ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f303770a);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f303771b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((Number) it.next()).intValue());
        }
        jSONObject.put("size", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        Iterator it5 = this.f303772c.iterator();
        while (it5.hasNext()) {
            jSONArray2.put(((Number) it5.next()).longValue());
        }
        jSONObject.put("time", jSONArray2);
        return jSONObject;
    }
}
