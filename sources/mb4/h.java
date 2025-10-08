package mb4;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class h extends ou4.a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f303791a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f303792b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final d f303793c = new d();

    /* renamed from: d, reason: collision with root package name */
    public boolean f303794d = true;

    @Override // ou4.a
    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.f303794d) {
            jSONObject.put("status", this.f303793c.b());
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f303791a.iterator();
        while (it.hasNext()) {
            jSONArray.put(((f) it.next()).b());
        }
        jSONObject.put("mediaList", jSONArray);
        ArrayList arrayList = this.f303792b;
        if (!arrayList.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                jSONArray2.put(((b) it5.next()).b());
            }
            jSONObject.put("editList", jSONArray2);
        }
        return jSONObject;
    }
}
