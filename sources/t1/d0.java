package t1;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class d0 extends c0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(l0 map) {
        super(map);
        kotlin.jvm.internal.o.g(map, "map");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        m0.a();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        m0.a();
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f360119d.containsValue(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        Collection collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f360119d.containsValue(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        l0 l0Var = this.f360119d;
        return new x0(l0Var, ((l1.c) l0Var.b().f360152c.entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        Object next;
        l0 l0Var = this.f360119d;
        Iterator it = ((a0) l0Var.f360155e).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((Map.Entry) next).getValue(), obj)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        l0Var.remove(entry.getKey());
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection elements) {
        l1.f fVar;
        int i16;
        boolean z16;
        m mVarI;
        kotlin.jvm.internal.o.g(elements, "elements");
        Set setV0 = ph5.n0.V0(elements);
        l0 l0Var = this.f360119d;
        boolean z17 = false;
        do {
            synchronized (m0.f360163a) {
                k0 k0Var = (k0) z.h((k0) l0Var.f360154d, z.i());
                fVar = k0Var.f360152c;
                i16 = k0Var.f360153d;
            }
            kotlin.jvm.internal.o.d(fVar);
            n1.f fVar2 = new n1.f((n1.d) fVar);
            Object it = ((a0) l0Var.f360155e).iterator();
            while (true) {
                z16 = true;
                if (!((v0) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((u0) it).next();
                if (setV0.contains(entry.getValue())) {
                    fVar2.remove(entry.getKey());
                    z17 = true;
                }
            }
            n1.d dVarB = fVar2.b();
            if (kotlin.jvm.internal.o.b(dVarB, fVar)) {
                break;
            }
            synchronized (m0.f360163a) {
                k0 k0Var2 = (k0) l0Var.f360154d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    k0 k0Var3 = (k0) z.u(k0Var2, l0Var, mVarI);
                    if (k0Var3.f360153d == i16) {
                        k0Var3.c(dVarB);
                        k0Var3.f360153d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, l0Var);
            }
        } while (!z16);
        return z17;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection elements) {
        l1.f fVar;
        int i16;
        boolean z16;
        m mVarI;
        kotlin.jvm.internal.o.g(elements, "elements");
        Set setV0 = ph5.n0.V0(elements);
        l0 l0Var = this.f360119d;
        boolean z17 = false;
        do {
            synchronized (m0.f360163a) {
                k0 k0Var = (k0) z.h((k0) l0Var.f360154d, z.i());
                fVar = k0Var.f360152c;
                i16 = k0Var.f360153d;
            }
            kotlin.jvm.internal.o.d(fVar);
            n1.f fVar2 = new n1.f((n1.d) fVar);
            Object it = ((a0) l0Var.f360155e).iterator();
            while (true) {
                z16 = true;
                if (!((v0) it).hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) ((u0) it).next();
                if (!setV0.contains(entry.getValue())) {
                    fVar2.remove(entry.getKey());
                    z17 = true;
                }
            }
            n1.d dVarB = fVar2.b();
            if (kotlin.jvm.internal.o.b(dVarB, fVar)) {
                break;
            }
            synchronized (m0.f360163a) {
                k0 k0Var2 = (k0) l0Var.f360154d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    k0 k0Var3 = (k0) z.u(k0Var2, l0Var, mVarI);
                    if (k0Var3.f360153d == i16) {
                        k0Var3.c(dVarB);
                        k0Var3.f360153d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, l0Var);
            }
        } while (!z16);
        return z17;
    }
}
