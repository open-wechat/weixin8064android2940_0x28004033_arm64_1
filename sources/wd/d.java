package wd;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes8.dex */
public abstract class d {
    public static final e a(String str, String str2) {
        JSONArray jSONArray;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            JSONArray jSONArray2 = new JSONArray(str);
            if (str2 == null || str2.length() == 0) {
                jSONArray = null;
            } else {
                try {
                    jSONArray = new JSONArray(str2);
                } catch (JSONException e16) {
                    m2.e("Luggage.ExptMapping", "createForFeatureValue(" + str2 + ") toJSONArray get exception:" + e16, null);
                }
            }
            e eVar = new e(null);
            try {
                je.e.b(jSONArray2, new b(eVar));
                if (jSONArray != null) {
                    je.e.b(jSONArray, new c(eVar));
                }
            } catch (JSONException e17) {
                m2.e("Luggage.ExptMapping", "createForFeatureValue(" + str + ") fill mapping get exception:" + e17, null);
            }
            return eVar;
        } catch (JSONException e18) {
            m2.e("Luggage.ExptMapping", "createForFeatureValue(" + str + ") toJSONArray get exception:" + e18, null);
            return null;
        }
    }
}
