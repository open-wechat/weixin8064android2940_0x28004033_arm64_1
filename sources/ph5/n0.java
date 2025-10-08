package ph5;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* loaded from: classes12.dex */
public abstract class n0 extends j0 {
    public static final List A0(List list, ji5.k indices) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(indices, "indices");
        return indices.isEmpty() ? p0.f327427d : Q0(list.subList(indices.h().intValue(), indices.g().intValue() + 1));
    }

    public static final List B0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            List listS0 = S0(iterable);
            g0.s(listS0);
            return listS0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return Q0(iterable);
        }
        Object[] array = collection.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        kotlin.jvm.internal.o.g(comparableArr, "<this>");
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        return v.f(array);
    }

    public static final List C0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        return D0(iterable, rh5.d.f345993d);
    }

    public static final List D0(Iterable iterable, Comparator comparator) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listS0 = S0(iterable);
            g0.t(listS0, comparator);
            return listS0;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return Q0(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        v.z(array, comparator);
        return v.f(array);
    }

    public static final Set E0(Iterable iterable, Iterable other) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(other, "other");
        Set setU0 = U0(iterable);
        setU0.removeAll(h0.w(other));
        return setU0;
    }

    public static final float F0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += ((Number) it.next()).floatValue();
        }
        return fFloatValue;
    }

    public static final int G0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) it.next()).intValue();
        }
        return iIntValue;
    }

    public static final vk5.l H(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        return new k0(iterable);
    }

    public static final long H0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        return jLongValue;
    }

    public static final double I(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dFloatValue = 0.0d;
        int i16 = 0;
        while (it.hasNext()) {
            dFloatValue += ((Number) it.next()).floatValue();
            i16++;
            if (i16 < 0) {
                c0.o();
                throw null;
            }
        }
        if (i16 == 0) {
            return Double.NaN;
        }
        return dFloatValue / i16;
    }

    public static final List I0(Iterable iterable, int i16) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        int i17 = 0;
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i16 + " is less than zero.").toString());
        }
        if (i16 == 0) {
            return p0.f327427d;
        }
        if (iterable instanceof Collection) {
            if (i16 >= ((Collection) iterable).size()) {
                return Q0(iterable);
            }
            if (i16 == 1) {
                return b0.c(U(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i16);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
            i17++;
            if (i17 == i16) {
                break;
            }
        }
        return c0.l(arrayList);
    }

    public static final double J(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dIntValue = 0.0d;
        int i16 = 0;
        while (it.hasNext()) {
            dIntValue += ((Number) it.next()).intValue();
            i16++;
            if (i16 < 0) {
                c0.o();
                throw null;
            }
        }
        if (i16 == 0) {
            return Double.NaN;
        }
        return dIntValue / i16;
    }

    public static final List J0(List list, int i16) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i16 + " is less than zero.").toString());
        }
        if (i16 == 0) {
            return p0.f327427d;
        }
        int size = list.size();
        if (i16 >= size) {
            return Q0(list);
        }
        if (i16 == 1) {
            return b0.c(g0(list));
        }
        ArrayList arrayList = new ArrayList(i16);
        if (list instanceof RandomAccess) {
            for (int i17 = size - i16; i17 < size; i17++) {
                arrayList.add(list.get(i17));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i16);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    public static final double K(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        double dLongValue = 0.0d;
        int i16 = 0;
        while (it.hasNext()) {
            dLongValue += ((Number) it.next()).longValue();
            i16++;
            if (i16 < 0) {
                c0.o();
                throw null;
            }
        }
        if (i16 == 0) {
            return Double.NaN;
        }
        return dLongValue / i16;
    }

    public static final boolean[] K0(Collection collection) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            zArr[i16] = ((Boolean) it.next()).booleanValue();
            i16++;
        }
        return zArr;
    }

    public static final List L(Iterable iterable, int i16) {
        Iterator it;
        kotlin.jvm.internal.o.g(iterable, "<this>");
        s1.a(i16, i16);
        if (!(iterable instanceof RandomAccess) || !(iterable instanceof List)) {
            ArrayList arrayList = new ArrayList();
            Iterator iterator = iterable.iterator();
            kotlin.jvm.internal.o.g(iterator, "iterator");
            if (iterator.hasNext()) {
                r1 r1Var = new r1(i16, i16, iterator, false, true, null);
                vk5.m mVar = new vk5.m();
                mVar.f384148g = uh5.f.a(r1Var, mVar, mVar);
                it = mVar;
            } else {
                it = o0.f327424d;
            }
            while (it.hasNext()) {
                arrayList.add((List) it.next());
            }
            return arrayList;
        }
        List list = (List) iterable;
        int size = list.size();
        ArrayList arrayList2 = new ArrayList((size / i16) + (size % i16 == 0 ? 0 : 1));
        int i17 = 0;
        while (true) {
            if (!(i17 >= 0 && i17 < size)) {
                return arrayList2;
            }
            int i18 = size - i17;
            if (i16 <= i18) {
                i18 = i16;
            }
            ArrayList arrayList3 = new ArrayList(i18);
            for (int i19 = 0; i19 < i18; i19++) {
                arrayList3.add(list.get(i19 + i17));
            }
            arrayList2.add(arrayList3);
            i17 += i16;
        }
    }

    public static final byte[] L0(Collection collection) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        byte[] bArr = new byte[collection.size()];
        Iterator it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            bArr[i16] = ((Number) it.next()).byteValue();
            i16++;
        }
        return bArr;
    }

    public static final boolean M(Iterable iterable, Object obj) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).contains(obj) : Z(iterable, obj) >= 0;
    }

    public static final Collection M0(Iterable iterable, Collection destination) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(destination, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    public static final int N(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        Iterator it = iterable.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            it.next();
            i16++;
            if (i16 < 0) {
                c0.o();
                throw null;
            }
        }
        return i16;
    }

    public static final float[] N0(Collection collection) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        float[] fArr = new float[collection.size()];
        Iterator it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            fArr[i16] = ((Number) it.next()).floatValue();
            i16++;
        }
        return fArr;
    }

    public static final List O(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        return Q0(U0(iterable));
    }

    public static final HashSet O0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        HashSet hashSet = new HashSet(b1.c(d0.q(iterable, 12)));
        M0(iterable, hashSet);
        return hashSet;
    }

    public static final List P(Iterable iterable, int i16) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(iterable, "<this>");
        int i17 = 0;
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i16 + " is less than zero.").toString());
        }
        if (i16 == 0) {
            return Q0(iterable);
        }
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            int size = collection.size() - i16;
            if (size <= 0) {
                return p0.f327427d;
            }
            if (size == 1) {
                return b0.c(f0(iterable));
            }
            arrayList = new ArrayList(size);
            if (iterable instanceof List) {
                if (iterable instanceof RandomAccess) {
                    int size2 = collection.size();
                    while (i16 < size2) {
                        arrayList.add(((List) iterable).get(i16));
                        i16++;
                    }
                } else {
                    ListIterator listIterator = ((List) iterable).listIterator(i16);
                    while (listIterator.hasNext()) {
                        arrayList.add(listIterator.next());
                    }
                }
                return arrayList;
            }
        } else {
            arrayList = new ArrayList();
        }
        for (Object obj : iterable) {
            if (i17 >= i16) {
                arrayList.add(obj);
            } else {
                i17++;
            }
        }
        return c0.l(arrayList);
    }

    public static final int[] P0(Collection collection) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            iArr[i16] = ((Number) it.next()).intValue();
            i16++;
        }
        return iArr;
    }

    public static final List Q(List list, int i16) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (i16 >= 0) {
            int size = list.size() - i16;
            return I0(list, size >= 0 ? size : 0);
        }
        throw new IllegalArgumentException(("Requested element count " + i16 + " is less than zero.").toString());
    }

    public static final List Q0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return c0.l(S0(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return p0.f327427d;
        }
        if (size != 1) {
            return T0(collection);
        }
        return b0.c(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
    }

    public static final Object R(Iterable iterable, int i16) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        boolean z16 = iterable instanceof List;
        if (z16) {
            return ((List) iterable).get(i16);
        }
        l0 l0Var = new l0(i16);
        int i17 = 0;
        if (z16) {
            List list = (List) iterable;
            if (i16 >= 0 && i16 < list.size()) {
                i17 = 1;
            }
            if (i17 != 0) {
                return list.get(i16);
            }
            l0Var.invoke(Integer.valueOf(i16));
            throw null;
        }
        if (i16 < 0) {
            l0Var.invoke(Integer.valueOf(i16));
            throw null;
        }
        for (Object obj : iterable) {
            int i18 = i17 + 1;
            if (i16 == i17) {
                return obj;
            }
            i17 = i18;
        }
        l0Var.invoke(Integer.valueOf(i16));
        throw null;
    }

    public static final long[] R0(Collection collection) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        long[] jArr = new long[collection.size()];
        Iterator it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            jArr[i16] = ((Number) it.next()).longValue();
            i16++;
        }
        return jArr;
    }

    public static final List S(Iterable iterable, di5.l predicate) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(predicate, "predicate");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List S0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return T0((Collection) iterable);
        }
        ArrayList arrayList = new ArrayList();
        M0(iterable, arrayList);
        return arrayList;
    }

    public static final List T(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List T0(Collection collection) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        return new ArrayList(collection);
    }

    public static final Object U(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof List) {
            return V((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    public static final Set U0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return new LinkedHashSet((Collection) iterable);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        M0(iterable, linkedHashSet);
        return linkedHashSet;
    }

    public static final Object V(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static final Set V0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        boolean z16 = iterable instanceof Collection;
        r0 r0Var = r0.f327433d;
        if (!z16) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            M0(iterable, linkedHashSet);
            LinkedHashSet linkedHashSet2 = linkedHashSet;
            int size = linkedHashSet2.size();
            return size != 0 ? size != 1 ? linkedHashSet2 : o1.a(linkedHashSet2.iterator().next()) : r0Var;
        }
        Collection collection = (Collection) iterable;
        int size2 = collection.size();
        if (size2 == 0) {
            return r0Var;
        }
        if (size2 == 1) {
            return o1.a(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet(b1.c(collection.size()));
        M0(iterable, linkedHashSet3);
        return linkedHashSet3;
    }

    public static final Object W(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static final Iterable W0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        return new v0(new m0(iterable));
    }

    public static final Object X(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final List X0(Iterable iterable, Iterable other) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(other, "other");
        Iterator it = iterable.iterator();
        Iterator it5 = other.iterator();
        ArrayList arrayList = new ArrayList(Math.min(d0.q(iterable, 10), d0.q(other, 10)));
        while (it.hasNext() && it5.hasNext()) {
            arrayList.add(new oh5.l(it.next(), it5.next()));
        }
        return arrayList;
    }

    public static final Object Y(List list, int i16) {
        kotlin.jvm.internal.o.g(list, "<this>");
        boolean z16 = false;
        if (i16 >= 0 && i16 < list.size()) {
            z16 = true;
        }
        if (z16) {
            return list.get(i16);
        }
        return null;
    }

    public static final int Z(Iterable iterable, Object obj) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i16 = 0;
        for (Object obj2 : iterable) {
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            if (kotlin.jvm.internal.o.b(obj, obj2)) {
                return i16;
            }
            i16++;
        }
        return -1;
    }

    public static final int a0(List list, Object obj) {
        kotlin.jvm.internal.o.g(list, "<this>");
        return list.indexOf(obj);
    }

    public static final Set b0(Iterable iterable, Iterable other) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(other, "other");
        Set setU0 = U0(iterable);
        setU0.retainAll(h0.w(other));
        return setU0;
    }

    public static final Appendable c0(Iterable iterable, Appendable buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i16, CharSequence truncated, di5.l lVar) throws IOException {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(buffer, "buffer");
        kotlin.jvm.internal.o.g(separator, "separator");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(postfix, "postfix");
        kotlin.jvm.internal.o.g(truncated, "truncated");
        buffer.append(prefix);
        int i17 = 0;
        for (Object obj : iterable) {
            i17++;
            if (i17 > 1) {
                buffer.append(separator);
            }
            if (i16 >= 0 && i17 > i16) {
                break;
            }
            wk5.y.a(buffer, obj, lVar);
        }
        if (i16 >= 0 && i17 > i16) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    public static /* synthetic */ Appendable d0(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i16, CharSequence charSequence4, di5.l lVar, int i17, Object obj) throws IOException {
        c0(iterable, appendable, (i17 & 2) != 0 ? ", " : charSequence, (i17 & 4) != 0 ? "" : charSequence2, (i17 & 8) == 0 ? charSequence3 : "", (i17 & 16) != 0 ? -1 : i16, (i17 & 32) != 0 ? "..." : charSequence4, (i17 & 64) != 0 ? null : lVar);
        return appendable;
    }

    public static String e0(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i16, CharSequence charSequence4, di5.l lVar, int i17, Object obj) {
        CharSequence separator = (i17 & 1) != 0 ? ", " : charSequence;
        CharSequence prefix = (i17 & 2) != 0 ? "" : charSequence2;
        CharSequence postfix = (i17 & 4) == 0 ? charSequence3 : "";
        int i18 = (i17 & 8) != 0 ? -1 : i16;
        CharSequence truncated = (i17 & 16) != 0 ? "..." : charSequence4;
        di5.l lVar2 = (i17 & 32) != 0 ? null : lVar;
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(separator, "separator");
        kotlin.jvm.internal.o.g(prefix, "prefix");
        kotlin.jvm.internal.o.g(postfix, "postfix");
        kotlin.jvm.internal.o.g(truncated, "truncated");
        StringBuilder sb6 = new StringBuilder();
        c0(iterable, sb6, separator, prefix, postfix, i18, truncated, lVar2);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public static final Object f0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof List) {
            return g0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static final Object g0(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(c0.h(list));
    }

    public static final Object h0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(list.size() - 1);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static final Object i0(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    public static final List j0(Iterable iterable, di5.l transform) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(transform, "transform");
        ArrayList arrayList = new ArrayList(d0.q(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return arrayList;
    }

    public static final Comparable k0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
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

    public static final Float l0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static final Comparable m0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    public static final Float n0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static final List o0(Iterable iterable, Iterable elements) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(elements, "elements");
        Collection collectionW = h0.w(elements);
        if (collectionW.isEmpty()) {
            return Q0(iterable);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!collectionW.contains(obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List p0(Iterable iterable, Iterable elements) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        kotlin.jvm.internal.o.g(elements, "elements");
        if (iterable instanceof Collection) {
            return r0((Collection) iterable, elements);
        }
        ArrayList arrayList = new ArrayList();
        h0.u(arrayList, iterable);
        h0.u(arrayList, elements);
        return arrayList;
    }

    public static final List q0(Iterable iterable, Object obj) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof Collection) {
            return s0((Collection) iterable, obj);
        }
        ArrayList arrayList = new ArrayList();
        h0.u(arrayList, iterable);
        arrayList.add(obj);
        return arrayList;
    }

    public static final List r0(Collection collection, Iterable elements) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(elements, "elements");
        if (!(elements instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            h0.u(arrayList, elements);
            return arrayList;
        }
        Collection collection2 = (Collection) elements;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    public static final List s0(Collection collection, Object obj) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static final Object t0(Collection collection, hi5.e random) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(random, "random");
        if (collection.isEmpty()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return R(collection, random.d(collection.size()));
    }

    public static final Object u0(Collection collection, hi5.e random) {
        kotlin.jvm.internal.o.g(collection, "<this>");
        kotlin.jvm.internal.o.g(random, "random");
        if (collection.isEmpty()) {
            return null;
        }
        return R(collection, random.d(collection.size()));
    }

    public static final List v0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return Q0(iterable);
        }
        List listS0 = S0(iterable);
        Collections.reverse(listS0);
        return listS0;
    }

    public static final Object w0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof List) {
            return x0((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    public static final Object x0(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    public static final Object y0(Iterable iterable) {
        kotlin.jvm.internal.o.g(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.size() == 1) {
                return list.get(0);
            }
            return null;
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            return null;
        }
        return next;
    }

    public static final Object z0(List list) {
        kotlin.jvm.internal.o.g(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }
}
