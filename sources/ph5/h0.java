package ph5;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes11.dex */
public abstract class h0 extends g0 {
    public static final boolean A(List list, di5.l predicate) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return y(list, predicate, true);
    }

    public static final Object B(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    public static final Object C(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(c0.h(list));
    }

    public static final Object D(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(c0.h(list));
    }

    public static final boolean u(Collection collection, Iterable elements) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(elements, "elements");
        if (elements instanceof Collection) {
            return collection.addAll((Collection) elements);
        }
        Iterator it = elements.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z16 = true;
            }
        }
        return z16;
    }

    public static final boolean v(Collection collection, Object[] elements) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(elements, "elements");
        return collection.addAll(v.f(elements));
    }

    public static final Collection w(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        return iterable instanceof Collection ? (Collection) iterable : n0.Q0(iterable);
    }

    public static final boolean x(Iterable iterable, di5.l lVar, boolean z16) {
        Iterator it = iterable.iterator();
        boolean z17 = false;
        while (it.hasNext()) {
            if (((Boolean) lVar.invoke(it.next())).booleanValue() == z16) {
                it.remove();
                z17 = true;
            }
        }
        return z17;
    }

    public static final boolean y(List list, di5.l lVar, boolean z16) {
        int i16;
        if (!(list instanceof RandomAccess)) {
            kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            if (!(list instanceof ei5.a) || (list instanceof ei5.c)) {
                return x(list, lVar, z16);
            }
            kotlin.jvm.internal.m0.j(list, "kotlin.collections.MutableIterable");
            throw null;
        }
        int iH = c0.h(list);
        if (iH >= 0) {
            int i17 = 0;
            i16 = 0;
            while (true) {
                Object obj = list.get(i17);
                if (((Boolean) lVar.invoke(obj)).booleanValue() != z16) {
                    if (i16 != i17) {
                        list.set(i16, obj);
                    }
                    i16++;
                }
                if (i17 == iH) {
                    break;
                }
                i17++;
            }
        } else {
            i16 = 0;
        }
        if (i16 >= list.size()) {
            return false;
        }
        int iH2 = c0.h(list);
        if (i16 > iH2) {
            return true;
        }
        while (true) {
            list.remove(iH2);
            if (iH2 == i16) {
                return true;
            }
            iH2--;
        }
    }

    public static final boolean z(Iterable iterable, di5.l predicate) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return x(iterable, predicate, true);
    }
}
