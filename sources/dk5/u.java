package dk5;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes14.dex */
public abstract class u {
    public static final Set a(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setC = ((s) it.next()).c();
            if (setC == null) {
                return null;
            }
            ph5.h0.u(hashSet, setC);
        }
        return hashSet;
    }
}
