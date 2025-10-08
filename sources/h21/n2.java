package h21;

import com.google.android.gms.dynamite.ProviderConstants;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.rl6;
import wq4.y7;

/* loaded from: classes4.dex */
public enum n2 {
    ;

    public static y7 a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AppConfig");
        y7 y7Var = new y7();
        if (jSONObjectOptJSONObject != null) {
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("VersionList");
            y7Var.f414966d = new LinkedList();
            if (jSONArrayOptJSONArray != null) {
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i16);
                    rl6 rl6Var = new rl6();
                    rl6Var.f409169d = jSONObjectOptJSONObject2.optInt("type");
                    rl6Var.f409170e = jSONObjectOptJSONObject2.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION);
                    y7Var.f414966d.add(rl6Var);
                }
            }
        }
        return y7Var;
    }

    public static n2 valueOf(String str) {
        s.e.a(Enum.valueOf(n2.class, str));
        return null;
    }
}
