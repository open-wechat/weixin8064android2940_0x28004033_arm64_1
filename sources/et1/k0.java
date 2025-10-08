package et1;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public final class k0 {
    public k0(kotlin.jvm.internal.i iVar) {
    }

    public final i0 a(Map map) {
        kotlin.jvm.internal.o.g(map, "map");
        l0 l0Var = new l0();
        ArrayList arrayList = new ArrayList(map.size());
        ArrayList arrayList2 = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            r rVar = (r) entry.getValue();
            arrayList.add(str);
            arrayList2.add(rVar);
        }
        l0Var.f223824d = (String[]) arrayList.toArray(new String[0]);
        l0Var.f223825e = (r[]) arrayList2.toArray(new r[0]);
        return l0Var;
    }
}
