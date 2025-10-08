package uq1;

import bv4.w;
import io.flutter.plugin.common.JSONUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes11.dex */
public class k extends w implements nq1.e {

    /* renamed from: e, reason: collision with root package name */
    public static volatile k f374803e;

    /* renamed from: d, reason: collision with root package name */
    public final Map f374804d = new HashMap();

    private k() {
    }

    public static k da() {
        if (f374803e == null) {
            synchronized (k.class) {
                if (f374803e == null) {
                    f374803e = new k();
                }
            }
        }
        return f374803e;
    }

    public final Map aa(Map map) {
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj instanceof Map) {
                try {
                    map2.put(str, aa((Map) obj));
                } catch (Exception unused) {
                }
            } else if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(ga(it.next()));
                }
                map2.put(str, arrayList);
            } else {
                map2.put(str, ga(obj));
            }
        }
        return map2;
    }

    public final Map fa(Map map, Map map2, sq1.d dVar) {
        int i16;
        if (map2 != null && map != null && map.size() > 0 && dVar.f357940a == 1 && ((i16 = dVar.f357941b) == 5 || i16 == 9 || i16 == 999)) {
            for (String str : map.keySet()) {
                if (!map2.containsKey(str)) {
                    map2.put(str, map.get(str));
                }
            }
        }
        return map2;
    }

    public final Object ga(Object obj) {
        if (obj == null || !(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        try {
            if (str.contains("s|")) {
                String[] strArrSplit = str.split("s\\|");
                return strArrSplit.length > 0 ? strArrSplit[strArrSplit.length - 1] : obj;
            }
            if (str.contains("i|")) {
                String[] strArrSplit2 = str.split("i\\|");
                return strArrSplit2.length > 0 ? Long.valueOf(Long.parseLong(strArrSplit2[strArrSplit2.length - 1])) : obj;
            }
            if (str.contains("d|")) {
                String[] strArrSplit3 = str.split("d\\|");
                return strArrSplit3.length > 0 ? Double.valueOf(Double.parseDouble(strArrSplit3[strArrSplit3.length - 1])) : obj;
            }
            if (str.contains("b|")) {
                String[] strArrSplit4 = str.split("b\\|");
                return strArrSplit4.length > 0 ? Boolean.valueOf(Boolean.parseBoolean(strArrSplit4[strArrSplit4.length - 1])) : obj;
            }
            if (str.contains("jm|")) {
                String[] strArrSplit5 = str.split("jm\\|");
                return strArrSplit5.length > 0 ? JSONUtil.unwrap(new JSONObject(strArrSplit5[strArrSplit5.length - 1])) : obj;
            }
            if (!str.contains("jl|")) {
                return obj;
            }
            String[] strArrSplit6 = str.split("jl\\|");
            return strArrSplit6.length > 0 ? JSONUtil.unwrap(new JSONArray(strArrSplit6[strArrSplit6.length - 1])) : obj;
        } catch (Exception unused) {
            return obj;
        }
    }
}
