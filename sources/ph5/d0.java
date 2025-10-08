package ph5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class d0 extends c0 {
    public static final int q(Iterable iterable, int i16) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i16;
    }

    public static final List r(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            h0.u(arrayList, (Iterable) it.next());
        }
        return arrayList;
    }
}
