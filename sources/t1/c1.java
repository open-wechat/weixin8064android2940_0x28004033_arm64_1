package t1;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class c1 implements List, ei5.d {

    /* renamed from: d, reason: collision with root package name */
    public final i0 f360120d;

    /* renamed from: e, reason: collision with root package name */
    public final int f360121e;

    /* renamed from: f, reason: collision with root package name */
    public int f360122f;

    /* renamed from: g, reason: collision with root package name */
    public int f360123g;

    public c1(i0 parentList, int i16, int i17) {
        kotlin.jvm.internal.o.g(parentList, "parentList");
        this.f360120d = parentList;
        this.f360121e = i16;
        this.f360122f = parentList.h();
        this.f360123g = i17 - i16;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        d();
        int i16 = this.f360121e + this.f360123g;
        i0 i0Var = this.f360120d;
        i0Var.add(i16, obj);
        this.f360123g++;
        this.f360122f = i0Var.h();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return addAll(this.f360123g, elements);
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        int i16;
        l1.e eVar;
        m mVarI;
        boolean z16;
        if (this.f360123g > 0) {
            d();
            i0 i0Var = this.f360120d;
            int i17 = this.f360121e;
            int i18 = this.f360123g + i17;
            i0Var.getClass();
            do {
                Object obj = j0.f360150a;
                synchronized (obj) {
                    f0 f0Var = (f0) z.h((f0) i0Var.f360147d, z.i());
                    i16 = f0Var.f360139d;
                    eVar = f0Var.f360138c;
                }
                kotlin.jvm.internal.o.d(eVar);
                l1.d dVarZ = eVar.z();
                dVarZ.subList(i17, i18).clear();
                l1.e eVarG = ((m1.h) dVarZ).g();
                if (kotlin.jvm.internal.o.b(eVarG, eVar)) {
                    break;
                }
                synchronized (obj) {
                    f0 f0Var2 = (f0) i0Var.f360147d;
                    synchronized (z.f360214b) {
                        mVarI = z.i();
                        f0 f0Var3 = (f0) z.u(f0Var2, i0Var, mVarI);
                        if (f0Var3.f360139d == i16) {
                            f0Var3.c(eVarG);
                            z16 = true;
                            f0Var3.f360139d++;
                        } else {
                            z16 = false;
                        }
                    }
                    z.m(mVarI, i0Var);
                }
            } while (!z16);
            this.f360123g = 0;
            this.f360122f = this.f360120d.h();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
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

    public final void d() {
        if (this.f360120d.h() != this.f360122f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public Object get(int i16) {
        d();
        j0.a(i16, this.f360123g);
        return this.f360120d.get(this.f360121e + i16);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        d();
        int i16 = this.f360123g;
        int i17 = this.f360121e;
        Iterator it = ji5.p.l(i17, i16 + i17).iterator();
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            if (kotlin.jvm.internal.o.b(obj, this.f360120d.get(iB))) {
                return iB - i17;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f360123g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        d();
        int i16 = this.f360123g;
        int i17 = this.f360121e;
        for (int i18 = (i16 + i17) - 1; i18 >= i17; i18--) {
            if (kotlin.jvm.internal.o.b(obj, this.f360120d.get(i18))) {
                return i18 - i17;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        Iterator it = elements.iterator();
        while (true) {
            boolean z16 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z16) {
                    z16 = true;
                }
            }
            return z16;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection elements) {
        int i16;
        l1.e eVar;
        m mVarI;
        boolean z16;
        kotlin.jvm.internal.o.g(elements, "elements");
        d();
        i0 i0Var = this.f360120d;
        int i17 = this.f360121e;
        int i18 = this.f360123g + i17;
        i0Var.getClass();
        int size = i0Var.size();
        do {
            Object obj = j0.f360150a;
            synchronized (obj) {
                f0 f0Var = (f0) z.h((f0) i0Var.f360147d, z.i());
                i16 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.d dVarZ = eVar.z();
            dVarZ.subList(i17, i18).retainAll(elements);
            l1.e eVarG = ((m1.h) dVarZ).g();
            if (kotlin.jvm.internal.o.b(eVarG, eVar)) {
                break;
            }
            synchronized (obj) {
                f0 f0Var2 = (f0) i0Var.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, i0Var, mVarI);
                    if (f0Var3.f360139d == i16) {
                        f0Var3.c(eVarG);
                        f0Var3.f360139d++;
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, i0Var);
            }
        } while (!z16);
        int size2 = size - i0Var.size();
        if (size2 > 0) {
            this.f360122f = this.f360120d.h();
            this.f360123g -= size2;
        }
        return size2 > 0;
    }

    @Override // java.util.List
    public Object set(int i16, Object obj) {
        j0.a(i16, this.f360123g);
        d();
        int i17 = i16 + this.f360121e;
        i0 i0Var = this.f360120d;
        Object obj2 = i0Var.set(i17, obj);
        this.f360122f = i0Var.h();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f360123g;
    }

    @Override // java.util.List
    public List subList(int i16, int i17) {
        if (!((i16 >= 0 && i16 <= i17) && i17 <= this.f360123g)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        d();
        int i18 = this.f360121e;
        return new c1(this.f360120d, i16 + i18, i17 + i18);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i16) {
        d();
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = i16 - 1;
        return new b1(f0Var, this);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }

    @Override // java.util.List
    public boolean addAll(int i16, Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        d();
        int i17 = i16 + this.f360121e;
        i0 i0Var = this.f360120d;
        boolean zAddAll = i0Var.addAll(i17, elements);
        if (zAddAll) {
            this.f360123g += elements.size();
            this.f360122f = i0Var.h();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i16) {
        d();
        int i17 = this.f360121e + i16;
        i0 i0Var = this.f360120d;
        Object objRemove = i0Var.remove(i17);
        this.f360123g--;
        this.f360122f = i0Var.h();
        return objRemove;
    }

    @Override // java.util.List
    public void add(int i16, Object obj) {
        d();
        int i17 = this.f360121e + i16;
        i0 i0Var = this.f360120d;
        i0Var.add(i17, obj);
        this.f360123g++;
        this.f360122f = i0Var.h();
    }
}
