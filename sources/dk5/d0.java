package dk5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kk5.o0;

/* loaded from: classes14.dex */
public final class d0 {
    public d0(kotlin.jvm.internal.i iVar) {
    }

    public final s a(String message, Collection types) {
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(types, "types");
        Collection collection = types;
        ArrayList arrayList = new ArrayList(ph5.d0.q(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((o0) it.next()).U());
        }
        tk5.q qVarB = sk5.a.b(arrayList);
        int size = qVarB.size();
        s cVar = size != 0 ? size != 1 ? new c(message, (s[]) qVarB.toArray(new s[0]), null) : (s) qVarB.get(0) : r.f212256b;
        return qVarB.f365341d <= 1 ? cVar : new h0(message, cVar, null);
    }
}
