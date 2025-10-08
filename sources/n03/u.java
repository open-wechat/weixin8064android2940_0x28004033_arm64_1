package n03;

import java.util.Iterator;

/* loaded from: classes12.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public final v a(String value) {
        Object next;
        kotlin.jvm.internal.o.g(value, "value");
        Iterator<E> it = v.f307970m.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((v) next).f307971d, value)) {
                break;
            }
        }
        return (v) next;
    }
}
