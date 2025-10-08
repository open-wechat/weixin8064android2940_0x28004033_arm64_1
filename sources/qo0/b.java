package qo0;

import java.util.Iterator;
import kotlin.jvm.internal.i;

/* loaded from: classes6.dex */
public final class b {
    public b(i iVar) {
    }

    public final d a(int i16) {
        Object next;
        Iterator<E> it = d.f338340s.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((d) next).f338341d == i16) {
                break;
            }
        }
        d dVar = (d) next;
        return dVar == null ? d.f338330f : dVar;
    }
}
