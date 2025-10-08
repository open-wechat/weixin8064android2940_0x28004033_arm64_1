package n03;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public abstract class b {
    public static final boolean a(JSONObject result) {
        kotlin.jvm.internal.o.g(result, "result");
        return result.optInt("errCode") == 0;
    }

    public static final JSONObject b(int i16, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", i16);
        if (str == null) {
            Map map = a.f307914a;
            str = (String) a.f307914a.get(Integer.valueOf(i16));
            if (str == null) {
                str = "unknown error";
            }
        }
        jSONObject.put("errMsg", str);
        return jSONObject;
    }

    public static /* synthetic */ JSONObject c(int i16, String str, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            str = null;
        }
        return b(i16, str);
    }

    public static JSONObject d(Integer num, String str, int i16, Object obj) throws JSONException {
        if ((i16 & 1) != 0) {
            num = 0;
        }
        if ((i16 & 2) != 0) {
            str = "ok";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errCode", num);
        jSONObject.put("errMsg", str);
        return jSONObject;
    }
}
