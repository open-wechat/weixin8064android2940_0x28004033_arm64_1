package t1;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class i0 implements List, z0, ei5.d {

    /* renamed from: d */
    public a1 f360147d = new f0(m1.l.f301921f);

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        int i16;
        l1.e eVar;
        boolean z16;
        m mVarI;
        do {
            Object obj2 = j0.f360150a;
            synchronized (obj2) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i16 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.e eVarAdd = eVar.add(obj);
            z16 = false;
            if (kotlin.jvm.internal.o.b(eVarAdd, eVar)) {
                return false;
            }
            synchronized (obj2) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i16) {
                        f0Var3.c(eVarAdd);
                        f0Var3.f360139d++;
                        z16 = true;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i16, Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return k(new g0(i16, elements));
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        m mVarI;
        synchronized (j0.f360150a) {
            f0 f0Var = (f0) this.f360147d;
            synchronized (z.f360214b) {
                mVarI = z.i();
                f0 f0Var2 = (f0) z.u(f0Var, this, mVarI);
                f0Var2.c(m1.l.f301921f);
                f0Var2.f360139d++;
            }
            z.m(mVarI, this);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return ((m1.c) j().f360138c).contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return ((m1.c) j().f360138c).containsAll(elements);
    }

    @Override // t1.z0
    public void d(a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        value.f360113b = this.f360147d;
        this.f360147d = (f0) value;
    }

    @Override // t1.z0
    public a1 e(a1 a1Var, a1 a1Var2, a1 a1Var3) {
        y0.a(this, a1Var, a1Var2, a1Var3);
        return null;
    }

    @Override // t1.z0
    public a1 g() {
        return this.f360147d;
    }

    @Override // java.util.List
    public Object get(int i16) {
        return j().f360138c.get(i16);
    }

    public final int h() {
        return ((f0) z.h((f0) this.f360147d, z.i())).f360139d;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        return j().f360138c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return ((ph5.b) j().f360138c).isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    public final f0 j() {
        return (f0) z.q((f0) this.f360147d, this);
    }

    public final boolean k(di5.l lVar) {
        int i16;
        l1.e eVar;
        Object objInvoke;
        m mVarI;
        boolean z16;
        do {
            Object obj = j0.f360150a;
            synchronized (obj) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i16 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.d dVarZ = eVar.z();
            objInvoke = lVar.invoke(dVarZ);
            l1.e eVarG = ((m1.h) dVarZ).g();
            if (kotlin.jvm.internal.o.b(eVarG, eVar)) {
                break;
            }
            synchronized (obj) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i16) {
                        f0Var3.c(eVarG);
                        z16 = true;
                        f0Var3.f360139d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return ((Boolean) objInvoke).booleanValue();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        return j().f360138c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new s0(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i16) {
        int i17;
        l1.e eVar;
        m mVarI;
        boolean z16;
        Object obj = get(i16);
        do {
            Object obj2 = j0.f360150a;
            synchronized (obj2) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i17 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.e eVarY = eVar.y(i16);
            if (kotlin.jvm.internal.o.b(eVarY, eVar)) {
                break;
            }
            synchronized (obj2) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i17) {
                        f0Var3.c(eVarY);
                        z16 = true;
                        f0Var3.f360139d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return obj;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection elements) {
        int i16;
        l1.e eVar;
        boolean z16;
        m mVarI;
        kotlin.jvm.internal.o.g(elements, "elements");
        do {
            Object obj = j0.f360150a;
            synchronized (obj) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i16 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.e eVarU = ((m1.c) eVar).u(new m1.b(elements));
            z16 = false;
            if (kotlin.jvm.internal.o.b(eVarU, eVar)) {
                return false;
            }
            synchronized (obj) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i16) {
                        f0Var3.c(eVarU);
                        f0Var3.f360139d++;
                        z16 = true;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return k(new h0(elements));
    }

    @Override // java.util.List
    public Object set(int i16, Object obj) {
        int i17;
        l1.e eVar;
        m mVarI;
        boolean z16;
        Object obj2 = get(i16);
        do {
            Object obj3 = j0.f360150a;
            synchronized (obj3) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i17 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.e eVar2 = eVar.set(i16, obj);
            if (kotlin.jvm.internal.o.b(eVar2, eVar)) {
                break;
            }
            synchronized (obj3) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i17) {
                        f0Var3.c(eVar2);
                        z16 = true;
                        f0Var3.f360139d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return ((ph5.b) j().f360138c).d();
    }

    @Override // java.util.List
    public List subList(int i16, int i17) {
        if ((i16 >= 0 && i16 <= i17) && i17 <= size()) {
            return new c1(this, i16, i17);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection elements) {
        int i16;
        l1.e eVar;
        boolean z16;
        m mVarI;
        kotlin.jvm.internal.o.g(elements, "elements");
        do {
            Object obj = j0.f360150a;
            synchronized (obj) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i16 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.e eVarAddAll = eVar.addAll(elements);
            z16 = false;
            if (kotlin.jvm.internal.o.b(eVarAddAll, eVar)) {
                return false;
            }
            synchronized (obj) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i16) {
                        f0Var3.c(eVarAddAll);
                        f0Var3.f360139d++;
                        z16 = true;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return true;
    }

    @Override // java.util.List
    public ListIterator listIterator(int i16) {
        return new s0(this, i16);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }

    @Override // java.util.List
    public void add(int i16, Object obj) {
        int i17;
        l1.e eVar;
        m mVarI;
        boolean z16;
        do {
            Object obj2 = j0.f360150a;
            synchronized (obj2) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i17 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            l1.e eVarAdd = eVar.add(i16, obj);
            if (kotlin.jvm.internal.o.b(eVarAdd, eVar)) {
                return;
            }
            synchronized (obj2) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i17) {
                        f0Var3.c(eVarAdd);
                        z16 = true;
                        f0Var3.f360139d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int i16;
        l1.e eVar;
        boolean z16;
        m mVarI;
        do {
            Object obj2 = j0.f360150a;
            synchronized (obj2) {
                f0 f0Var = (f0) z.h((f0) this.f360147d, z.i());
                i16 = f0Var.f360139d;
                eVar = f0Var.f360138c;
            }
            kotlin.jvm.internal.o.d(eVar);
            m1.c cVar = (m1.c) eVar;
            int iIndexOf = cVar.indexOf(obj);
            l1.e eVarY = cVar;
            if (iIndexOf != -1) {
                eVarY = cVar.y(iIndexOf);
            }
            z16 = false;
            if (kotlin.jvm.internal.o.b(eVarY, eVar)) {
                return false;
            }
            synchronized (obj2) {
                f0 f0Var2 = (f0) this.f360147d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    f0 f0Var3 = (f0) z.u(f0Var2, this, mVarI);
                    if (f0Var3.f360139d == i16) {
                        f0Var3.c(eVarY);
                        f0Var3.f360139d++;
                        z16 = true;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return true;
    }
}
