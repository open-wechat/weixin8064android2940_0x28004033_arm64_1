package gj4;

import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class x2 {
    public static String a(String str, Map map, boolean z16, String str2) {
        return e("callback", str, map, null, z16, str2);
    }

    public static JSONObject b(Map map) throws JSONException {
        if (map == null || map.size() == 0) {
            return new JSONObject();
        }
        try {
            String str = (String) map.get("jsapi_callback_json_special_key");
            JSONObject jSONObject = new JSONObject();
            for (String str2 : map.keySet()) {
                if (str2 != null && !str2.equals("jsapi_callback_json_special_key")) {
                    if (str == null || !str2.equals(str)) {
                        jSONObject.put(str2, map.get(str2));
                    } else {
                        jSONObject.put(str, new JSONArray((String) map.get(str)));
                    }
                }
            }
            return jSONObject;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgWrapper", "convertMapToJSON fail, exception = " + e16.getMessage(), null);
            return null;
        }
    }

    public static String c(String str, Map map, boolean z16, String str2) {
        return e("event", str, map, null, z16, str2);
    }

    public static String d(String str, JSONObject jSONObject, boolean z16, String str2) {
        return e("event", str, null, jSONObject, z16, str2);
    }

    public static String e(String str, String str2, Map map, JSONObject jSONObject, boolean z16, String str3) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("__msg_type", str);
            if (str.equals("callback")) {
                jSONObject2.put("__callback_id", str2);
            } else if (str.equals("event")) {
                jSONObject2.put("__event_id", str2);
            }
            if (jSONObject == null) {
                jSONObject2.put("__params", b(map));
            } else {
                jSONObject2.put("__params", jSONObject);
            }
            if (!z16) {
                return jSONObject2.toString();
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("__json_message", jSONObject2);
                String strReplaceAll = jSONObject2.toString().replaceAll("\\\\/", "/");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgWrapper", "js digest verification contentStr = %s", strReplaceAll);
                String strB = rj.r.b(strReplaceAll + str3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgWrapper", "js digest verification shaStr = %s", strB);
                jSONObject3.put("__sha_key", strB);
                return jSONObject3.toString();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgWrapper", "build fail, exception = " + e16.getMessage(), null);
                return null;
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgWrapper", "build fail, exception = " + e17.getMessage(), null);
            return null;
        }
    }
}
