package ch5;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class a {
    public static Object a(Object obj) throws JSONException {
        StringBuilder sb6;
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object objA = a(it.next());
                    if (objA != null) {
                        jSONArray.put(objA);
                    }
                }
                return jSONArray;
            } catch (Exception e16) {
                b.a("enricwu.DataReportUtils", "[genJSONObject] object : " + obj + ", throw Exception : " + e16.getMessage());
            }
        } else {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    for (Object obj2 : map.keySet()) {
                        Object obj3 = map.get(obj2);
                        if (obj3 != null && (obj2 instanceof String) && (!(obj3 instanceof String) || !TextUtils.isEmpty((String) obj3))) {
                            String str = (String) obj2;
                            String lowerCase = str.toLowerCase(Locale.ROOT);
                            if (!TextUtils.equals(lowerCase, str)) {
                                if (a.b.c().f17a) {
                                    b.a("enricwu.DataReportUtils", "[genJSONObject] key contain upperCase, key : " + obj2);
                                } else {
                                    Objects.toString(obj2);
                                    sj.a aVar = b.f23893a;
                                }
                            }
                            Object objA2 = a(map.get(obj2));
                            if (objA2 != null) {
                                jSONObject.put(lowerCase, objA2);
                            }
                        }
                    }
                    return jSONObject;
                } catch (Exception e17) {
                    e = e17;
                    sb6 = new StringBuilder("[genJSONObject] object : ");
                }
            } else {
                if (!(obj instanceof Set)) {
                    if (!(obj instanceof String) && !(obj instanceof StringBuilder) && !(obj instanceof StringBuffer)) {
                        if ((obj instanceof Number) || (obj instanceof JSONObject) || (obj instanceof JSONArray)) {
                            return obj;
                        }
                        b.a("enricwu.DataReportUtils", "[genJSONObject] type is error, object : " + obj + ", type : " + obj.getClass());
                        return obj.toString();
                    }
                    String string = obj.toString();
                    try {
                        if (string.contains(",")) {
                            if (string.contains("|")) {
                                b.a("enricwu.DataReportUtils", "[genJSONObject] str contain '|' , str : ".concat(string));
                            }
                            return string.replace(",", "|");
                        }
                    } catch (Exception e18) {
                        b.a("enricwu.DataReportUtils", "[genJSONObject] object : " + obj + ", throw Exception : " + e18.getMessage());
                    }
                    return string;
                }
                Set set = (Set) obj;
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it5 = set.iterator();
                    while (it5.hasNext()) {
                        Object objA3 = a(it5.next());
                        if (objA3 != null) {
                            jSONArray2.put(objA3);
                        }
                    }
                    return jSONArray2;
                } catch (Exception e19) {
                    e = e19;
                    sb6 = new StringBuilder("[genJSONObject] object : ");
                }
            }
            sb6.append(obj);
            sb6.append(", throw Exception : ");
            sb6.append(e.getMessage());
            b.a("enricwu.DataReportUtils", sb6.toString());
        }
        return null;
    }
}
