package mb4;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class b extends ou4.a {

    /* renamed from: a, reason: collision with root package name */
    public int f303764a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f303765b = new ArrayList();

    @Override // ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.f303764a);
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f303765b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((Number) it.next()).longValue());
        }
        jSONObject.put("time", jSONArray);
        return jSONObject;
    }
}
