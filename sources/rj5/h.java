package rj5;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.r0;
import qj5.p;
import qj5.q;

/* loaded from: classes12.dex */
public final class h extends i {
    public h(q types, String[] strings) {
        o.g(types, "types");
        o.g(strings, "strings");
        List list = types.f337683f;
        Set setV0 = list.isEmpty() ? r0.f327433d : n0.V0(list);
        List<p> list2 = types.f337682e;
        o.f(list2, "getRecordList(...)");
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (p pVar : list2) {
            int i16 = pVar.f337669f;
            for (int i17 = 0; i17 < i16; i17++) {
                arrayList.add(pVar);
            }
        }
        arrayList.trimToSize();
        super(strings, setV0, arrayList);
    }
}
