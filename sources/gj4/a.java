package gj4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public Map f247333a;

    public static Map a(Bundle bundle) {
        Set<String> setKeySet;
        if (bundle == null || (setKeySet = bundle.keySet()) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        String string = bundle.getString("__json_key_set");
        if (!x8.K0(string)) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                int length = jSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    hashSet.add(jSONArray.getString(i16));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AbsMsgWrapper", "convertBundleToMap ex %s", e16.getMessage());
            }
        }
        boolean z16 = hashSet.size() > 0;
        HashMap map = new HashMap();
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            if (z16 && hashSet.contains(str) && (obj instanceof String)) {
                try {
                    map.put(str, new JSONObject((String) obj));
                } catch (Exception e17) {
                    map.put(str, obj);
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AbsMsgWrapper", "convertBundleToMap ex %s", e17.getMessage());
                }
            } else {
                map.put(str, obj);
            }
        }
        return map;
    }
}
