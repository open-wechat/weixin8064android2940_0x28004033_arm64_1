package xj;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final o a(String str) {
        Object next;
        kotlin.jvm.internal.o.g(str, "str");
        Iterator<E> it = o.f424063h.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((o) next).f424064d, str)) {
                break;
            }
        }
        o oVar = (o) next;
        return oVar == null ? o.f424061f : oVar;
    }
}
