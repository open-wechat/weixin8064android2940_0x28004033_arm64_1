package fr1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ym5.l;
import yq1.c;

/* loaded from: classes12.dex */
public class a implements b {
    public Map a(List list, c cVar, Map map, String str) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        if (cVar != null) {
            String str2 = cVar.f438679a;
            if (!l.e(str2)) {
                map3.put("page_id", str2);
            }
            Map map4 = cVar.f438680b;
            if (map4 != null && ((HashMap) map4).size() > 0) {
                map3.putAll(map4);
            }
        }
        if (map3.size() > 0) {
            if (!l.e(str) && (l.c(str, "biz_in") || l.c(str, "biz_out") || l.c(str, "session_in") || l.c(str, "session_out") || l.c(str, "page_in") || l.c(str, "page_out"))) {
                map2.putAll(map3);
            } else {
                map2.put("cur_page", map3);
            }
        }
        if (list != null && list.size() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int size = list.size() - 1; size >= 0; size--) {
                c cVar2 = (c) list.get(size);
                if (cVar2 != null) {
                    String str3 = cVar2.f438679a;
                    if (!l.e(str3)) {
                        map2.put("view_id", str3);
                        arrayList.add(0, str3);
                        Map map5 = cVar2.f438680b;
                        if (map5 != null && ((HashMap) map5).size() > 0) {
                            map2.putAll(map5);
                        }
                    }
                }
            }
            if (arrayList.size() > 0) {
                map2.put("view_path", arrayList);
            }
        }
        if (map != null && map.size() > 0) {
            map2.putAll(map);
        }
        return map2;
    }
}
