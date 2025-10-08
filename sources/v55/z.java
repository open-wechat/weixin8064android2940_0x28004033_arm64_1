package v55;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class z {
    public static Map a(Map map, f4.d... dVarArr) {
        if (dVarArr == null || dVarArr.length == 0) {
            return map != null ? new HashMap(map) : new HashMap();
        }
        HashMap map2 = map != null ? new HashMap(map) : new HashMap(dVarArr.length + 4);
        for (f4.d dVar : dVarArr) {
            map2.put(dVar.f225778a, dVar.f225779b);
        }
        return map2;
    }
}
