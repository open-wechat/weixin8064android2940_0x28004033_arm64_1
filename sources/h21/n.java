package h21;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class n {

    /* renamed from: h, reason: collision with root package name */
    public static final n f258248h = new n();

    /* renamed from: a, reason: collision with root package name */
    public final String f258249a;

    /* renamed from: b, reason: collision with root package name */
    public final String f258250b;

    /* renamed from: c, reason: collision with root package name */
    public final String f258251c;

    /* renamed from: d, reason: collision with root package name */
    public final String f258252d;

    /* renamed from: e, reason: collision with root package name */
    public final String f258253e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f258254f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f258255g;

    public n() {
        this.f258255g = new ArrayList();
        this.f258249a = "";
        this.f258250b = "";
        this.f258251c = "";
        this.f258252d = "";
        this.f258253e = "";
        this.f258254f = false;
    }

    public boolean a(String str) {
        Iterator it = this.f258255g.iterator();
        while (it.hasNext()) {
            if (((o) it.next()).f258262a.equals(ue.a0.a(str))) {
                return true;
            }
        }
        return false;
    }

    public n(JSONObject jSONObject, n nVar) throws JSONException {
        ArrayList arrayList = new ArrayList();
        this.f258255g = arrayList;
        nVar = nVar == null ? f258248h : nVar;
        this.f258249a = jSONObject.optString("position", nVar.f258249a);
        this.f258250b = jSONObject.optString("color", nVar.f258250b);
        this.f258251c = jSONObject.optString("selectedColor", nVar.f258251c);
        this.f258252d = jSONObject.optString("backgroundColor", nVar.f258252d);
        this.f258253e = jSONObject.optString("borderStyle", nVar.f258253e);
        this.f258254f = jSONObject.optBoolean("custom", nVar.f258254f);
        arrayList.addAll(nVar.f258255g);
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("list");
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                o oVar = new o(jSONArray.getJSONObject(i16));
                Iterator it = this.f258255g.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (TextUtils.equals(((o) it.next()).f258262a, oVar.f258262a)) {
                            it.remove();
                            break;
                        }
                    } else {
                        break;
                    }
                }
                this.f258255g.add(oVar);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandAppConfig", e16.getMessage(), null);
        }
    }
}
