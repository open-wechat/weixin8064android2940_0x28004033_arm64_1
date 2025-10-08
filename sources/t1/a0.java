package t1;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class a0 extends c0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(l0 map) {
        super(map);
        kotlin.jvm.internal.o.g(map, "map");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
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
    public final boolean contains(Object obj) {
        if (!((obj instanceof Map.Entry) && (!(obj instanceof ei5.a) || (obj instanceof ei5.e)))) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        return kotlin.jvm.internal.o.b(this.f360119d.get(element.getKey()), element.getValue());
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
            if (!contains((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        l0 l0Var = this.f360119d;
        return new u0(l0Var, ((l1.c) l0Var.b().f360152c.entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        if (!((obj instanceof Map.Entry) && (!(obj instanceof ei5.a) || (obj instanceof ei5.e)))) {
            return false;
        }
        Map.Entry element = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(element, "element");
        return this.f360119d.remove(element.getKey()) != null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        Iterator it = elements.iterator();
        while (true) {
            boolean z16 = false;
            while (it.hasNext()) {
                if (this.f360119d.remove(((Map.Entry) it.next()).getKey()) != null || z16) {
                    z16 = true;
                }
            }
            return z16;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection elements) {
        l1.f fVar;
        int i16;
        boolean z16;
        m mVarI;
        kotlin.jvm.internal.o.g(elements, "elements");
        Collection<Map.Entry> collection = elements;
        int iC = ph5.b1.c(ph5.d0.q(collection, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        for (Map.Entry entry : collection) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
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
                Map.Entry entry2 = (Map.Entry) ((u0) it).next();
                if ((linkedHashMap.containsKey(entry2.getKey()) && kotlin.jvm.internal.o.b(linkedHashMap.get(entry2.getKey()), entry2.getValue())) ? false : true) {
                    fVar2.remove(entry2.getKey());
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
