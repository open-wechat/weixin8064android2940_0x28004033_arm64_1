package ph5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class e1 extends d1 {
    public static final vk5.l s(Map map) {
        kotlin.jvm.internal.o.g(map, "<this>");
        return n0.H(map.entrySet());
    }

    public static final List t(Map map) {
        kotlin.jvm.internal.o.g(map, "<this>");
        int size = map.size();
        p0 p0Var = p0.f327427d;
        if (size == 0) {
            return p0Var;
        }
        Iterator it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return p0Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (!it.hasNext()) {
            return b0.c(new oh5.l(entry.getKey(), entry.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new oh5.l(entry.getKey(), entry.getValue()));
        do {
            Map.Entry entry2 = (Map.Entry) it.next();
            arrayList.add(new oh5.l(entry2.getKey(), entry2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }
}
