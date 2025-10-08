package px;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f331612a = new b();

    public final Map a(String json) {
        JSONObject jSONObject;
        o.g(json, "json");
        try {
            jSONObject = new JSONObject(json);
        } catch (Exception e16) {
            m2.e("GetFeatureListTask", e16.getMessage(), null);
            jSONObject = new JSONObject();
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject.length() == 0) {
            return linkedHashMap;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("feature_list");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(jSONObjectOptJSONObject.toString());
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                JSONObject jSONObject2 = new JSONObject((String) it.next());
                int iOptInt = jSONObject2.optInt("feature_id");
                String strOptString = jSONObject2.optString("feature_version");
                Integer numValueOf = Integer.valueOf(iOptInt);
                o.d(strOptString);
                linkedHashMap2.put(numValueOf, strOptString);
            } catch (Exception unused) {
            }
        }
        return linkedHashMap2;
    }
}
