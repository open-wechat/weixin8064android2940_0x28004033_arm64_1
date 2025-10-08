package m1;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class c extends ph5.h implements l1.e {
    @Override // java.util.Collection, java.util.List, l1.e
    public l1.e addAll(Collection elements) {
        o.g(elements, "elements");
        l1.d dVarZ = z();
        dVarZ.addAll(elements);
        return ((h) dVarZ).g();
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // ph5.b, java.util.Collection, java.util.List
    public boolean containsAll(Collection elements) {
        o.g(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // ph5.h, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // ph5.h, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // ph5.h, java.util.List
    public List subList(int i16, int i17) {
        return new l1.a(this, i16, i17);
    }
}
