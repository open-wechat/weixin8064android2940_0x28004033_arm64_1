package b35;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class w implements di5.l {
    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList snapshotList = (ArrayList) obj;
        kotlin.jvm.internal.o.g(snapshotList, "snapshotList");
        Iterator it = snapshotList.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (((s25.j) next).f351529e == s25.j.L) {
                it.remove();
            }
        }
        return oh5.f0.f319900a;
    }
}
