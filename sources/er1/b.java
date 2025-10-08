package er1;

import com.tencent.mm.sdk.platformtools.m2;
import cr1.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import ym5.l;

/* loaded from: classes14.dex */
public abstract class b {
    public static Object a(c cVar, String str) {
        if (cVar == null || l.e(str)) {
            return null;
        }
        return ((ConcurrentHashMap) cVar.f205532h).get(str);
    }

    public static Map b(String str, c cVar) {
        List list;
        Object obj;
        if (cVar == null || (list = cVar.f205531g) == null || ((CopyOnWriteArrayList) list).size() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (it.hasNext()) {
            tq1.a aVar = (tq1.a) it.next();
            if (aVar != null) {
                Map map2 = new HashMap();
                try {
                    map2 = aVar.b(str);
                } catch (Exception e16) {
                    m2.e("Amoeba.ViewDataEntityWrapper", "[getPageDynamicParams] getDynamicParams throw Exception : " + e16.getMessage(), null);
                }
                if (map2 != null && map2.size() > 0) {
                    for (String str2 : map2.keySet()) {
                        if (!l.e(str2) && (obj = map2.get(str2)) != null) {
                            map.put(str2, obj);
                        }
                    }
                }
            }
        }
        return map;
    }

    public static void c(c cVar, String str, Object obj) {
        if (cVar == null || l.e(str)) {
            return;
        }
        ((ConcurrentHashMap) cVar.f205532h).put(str, obj);
    }
}
