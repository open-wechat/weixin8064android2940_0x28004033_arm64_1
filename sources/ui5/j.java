package ui5;

import java.util.Iterator;

/* loaded from: classes14.dex */
public abstract class j {
    public static c a(k kVar, sj5.c fqName) {
        Object next;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        Iterator it = kVar.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((c) next).a(), fqName)) {
                break;
            }
        }
        return (c) next;
    }

    public static boolean b(k kVar, sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        return kVar.a(fqName) != null;
    }
}
