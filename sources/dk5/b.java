package dk5;

import java.util.Iterator;

/* loaded from: classes14.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final s a(String debugName, Iterable scopes) {
        r rVar;
        kotlin.jvm.internal.o.g(debugName, "debugName");
        kotlin.jvm.internal.o.g(scopes, "scopes");
        tk5.q qVar = new tk5.q();
        Iterator it = scopes.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            rVar = r.f212256b;
            if (!zHasNext) {
                break;
            }
            s sVar = (s) it.next();
            if (sVar != rVar) {
                if (sVar instanceof c) {
                    ph5.h0.v(qVar, ((c) sVar).f212211c);
                } else {
                    qVar.add(sVar);
                }
            }
        }
        int size = qVar.size();
        return size != 0 ? size != 1 ? new c(debugName, (s[]) qVar.toArray(new s[0]), null) : (s) qVar.get(0) : rVar;
    }
}
