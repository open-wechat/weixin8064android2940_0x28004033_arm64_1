package jc;

import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final j a(String value) {
        Object next;
        o.g(value, "value");
        Iterator<E> it = j.f279072i.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (o.b(((j) next).f279073d, value)) {
                break;
            }
        }
        j jVar = (j) next;
        return jVar == null ? j.f279069f : jVar;
    }
}
