package vk5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import ph5.n0;
import ph5.p0;

/* loaded from: classes10.dex */
public abstract class d0 extends w {
    public static final int f(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        Iterator it = lVar.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            it.next();
            i16++;
            if (i16 < 0) {
                ph5.c0.o();
                throw null;
            }
        }
        return i16;
    }

    public static final Object g(l lVar, int i16, di5.l defaultValue) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        if (i16 < 0) {
            return defaultValue.invoke(Integer.valueOf(i16));
        }
        int i17 = 0;
        for (Object obj : lVar) {
            int i18 = i17 + 1;
            if (i16 == i17) {
                return obj;
            }
            i17 = i18;
        }
        return defaultValue.invoke(Integer.valueOf(i16));
    }

    public static final l h(l lVar, di5.l predicate) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return new g(lVar, true, predicate);
    }

    public static final l i(l lVar, di5.l predicate) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return new g(lVar, false, predicate);
    }

    public static final Object j(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        Iterator it = lVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Sequence is empty.");
    }

    public static final Object k(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        Iterator it = lVar.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final l l(l lVar, di5.l transform) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(transform, "transform");
        return new i(lVar, transform, a0.f384102d);
    }

    public static final int m(l lVar, Object obj) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        int i16 = 0;
        for (Object obj2 : lVar) {
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(obj, obj2)) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    public static final l n(l lVar, di5.l transform) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(transform, "transform");
        return new j0(lVar, transform);
    }

    public static final l o(l lVar, di5.l transform) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(transform, "transform");
        return i(new j0(lVar, transform), y.f384155d);
    }

    public static final Comparable p(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        Iterator it = lVar.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) < 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static final l q(l lVar, di5.l action) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(action, "action");
        return n(lVar, new b0(action));
    }

    public static final l r(l lVar, Iterable elements) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(elements, "elements");
        return v.c(ph5.z.B(new l[]{lVar, n0.H(elements)}));
    }

    public static final l s(l lVar, Object obj) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        return v.c(ph5.z.B(new l[]{lVar, ph5.z.B(new Object[]{obj})}));
    }

    public static final l t(l lVar, l elements) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(elements, "elements");
        return v.c(ph5.z.B(new l[]{lVar, elements}));
    }

    public static final l u(l lVar, Comparator comparator) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(comparator, "comparator");
        return new c0(lVar, comparator);
    }

    public static final List v(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        Iterator it = lVar.iterator();
        if (!it.hasNext()) {
            return p0.f327427d;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return ph5.b0.c(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static final List w(l lVar) {
        kotlin.jvm.internal.o.g(lVar, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator it = lVar.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
