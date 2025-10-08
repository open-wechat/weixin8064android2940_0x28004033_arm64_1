package ph5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class c0 extends b0 {
    public static final ArrayList d(Object... elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new p(elements, true));
    }

    public static final int e(List list, int i16, int i17, di5.l comparison) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(comparison, "comparison");
        m(list.size(), i16, i17);
        int i18 = i17 - 1;
        while (i16 <= i18) {
            int i19 = (i16 + i18) >>> 1;
            int iIntValue = ((Number) comparison.invoke(list.get(i19))).intValue();
            if (iIntValue < 0) {
                i16 = i19 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i19;
                }
                i18 = i19 - 1;
            }
        }
        return -(i16 + 1);
    }

    public static int f(List list, Comparable comparable, int i16, int i17, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i16 = 0;
        }
        if ((i18 & 4) != 0) {
            i17 = list.size();
        }
        kotlin.jvm.internal.o.g(list, "<this>");
        m(list.size(), i16, i17);
        int i19 = i17 - 1;
        while (i16 <= i19) {
            int i26 = (i16 + i19) >>> 1;
            int iB = rh5.a.b((Comparable) list.get(i26), comparable);
            if (iB < 0) {
                i16 = i26 + 1;
            } else {
                if (iB <= 0) {
                    return i26;
                }
                i19 = i26 - 1;
            }
        }
        return -(i16 + 1);
    }

    public static final ji5.k g(Collection collection) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        return new ji5.k(0, collection.size() - 1);
    }

    public static final int h(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        return list.size() - 1;
    }

    public static final List i(Object... elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return elements.length > 0 ? v.f(elements) : p0.f327427d;
    }

    public static final List j(Object obj) {
        return obj != null ? b0.c(obj) : p0.f327427d;
    }

    public static final List k(Object... elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new p(elements, true));
    }

    public static final List l(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : b0.c(list.get(0)) : p0.f327427d;
    }

    public static final void m(int i16, int i17, int i18) {
        if (i17 > i18) {
            throw new IllegalArgumentException("fromIndex (" + i17 + ") is greater than toIndex (" + i18 + ").");
        }
        if (i17 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i17 + ") is less than zero.");
        }
        if (i18 <= i16) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i18 + ") is greater than size (" + i16 + ").");
    }

    public static final List n(Iterable iterable, hi5.e random) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(random, "random");
        List listS0 = n0.S0(iterable);
        for (int iH = h(listS0); iH > 0; iH--) {
            int iD = random.d(iH + 1);
            listS0.set(iD, listS0.set(iH, listS0.get(iD)));
        }
        return listS0;
    }

    public static final void o() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static final void p() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
