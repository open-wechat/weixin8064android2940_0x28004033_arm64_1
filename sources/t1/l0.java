package t1;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes12.dex */
public final class l0 implements Map, z0, ei5.f {

    /* renamed from: d, reason: collision with root package name */
    public a1 f360154d = new k0(n1.d.f308068f);

    /* renamed from: e, reason: collision with root package name */
    public final Set f360155e = new a0(this);

    /* renamed from: f, reason: collision with root package name */
    public final Set f360156f = new b0(this);

    /* renamed from: g, reason: collision with root package name */
    public final Collection f360157g = new d0(this);

    public final k0 b() {
        return (k0) z.q((k0) this.f360154d, this);
    }

    @Override // java.util.Map
    public void clear() {
        m mVarI;
        k0 k0Var = (k0) z.h((k0) this.f360154d, z.i());
        n1.d dVar = n1.d.f308068f;
        if (dVar != k0Var.f360152c) {
            synchronized (m0.f360163a) {
                k0 k0Var2 = (k0) this.f360154d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    k0 k0Var3 = (k0) z.u(k0Var2, this, mVarI);
                    k0Var3.c(dVar);
                    k0Var3.f360153d++;
                }
                z.m(mVarI, this);
            }
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return b().f360152c.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return b().f360152c.containsValue(obj);
    }

    @Override // t1.z0
    public void d(a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f360154d = (k0) value;
    }

    @Override // t1.z0
    public a1 e(a1 a1Var, a1 a1Var2, a1 a1Var3) {
        y0.a(this, a1Var, a1Var2, a1Var3);
        return null;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f360155e;
    }

    @Override // t1.z0
    public a1 g() {
        return this.f360154d;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return b().f360152c.get(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return b().f360152c.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f360156f;
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        l1.f fVar;
        int i16;
        V vPut;
        m mVarI;
        boolean z16;
        do {
            Object obj3 = m0.f360163a;
            synchronized (obj3) {
                k0 k0Var = (k0) z.h((k0) this.f360154d, z.i());
                fVar = k0Var.f360152c;
                i16 = k0Var.f360153d;
            }
            kotlin.jvm.internal.o.d(fVar);
            n1.f fVar2 = new n1.f((n1.d) fVar);
            vPut = fVar2.put(obj, obj2);
            n1.d dVarB = fVar2.b();
            if (kotlin.jvm.internal.o.b(dVarB, fVar)) {
                break;
            }
            synchronized (obj3) {
                k0 k0Var2 = (k0) this.f360154d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    k0 k0Var3 = (k0) z.u(k0Var2, this, mVarI);
                    if (k0Var3.f360153d == i16) {
                        k0Var3.c(dVarB);
                        z16 = true;
                        k0Var3.f360153d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return vPut;
    }

    @Override // java.util.Map
    public void putAll(Map from) {
        l1.f fVar;
        int i16;
        m mVarI;
        boolean z16;
        kotlin.jvm.internal.o.g(from, "from");
        do {
            Object obj = m0.f360163a;
            synchronized (obj) {
                k0 k0Var = (k0) z.h((k0) this.f360154d, z.i());
                fVar = k0Var.f360152c;
                i16 = k0Var.f360153d;
            }
            kotlin.jvm.internal.o.d(fVar);
            n1.f fVar2 = new n1.f((n1.d) fVar);
            fVar2.putAll(from);
            n1.d dVarB = fVar2.b();
            if (kotlin.jvm.internal.o.b(dVarB, fVar)) {
                return;
            }
            synchronized (obj) {
                k0 k0Var2 = (k0) this.f360154d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    k0 k0Var3 = (k0) z.u(k0Var2, this, mVarI);
                    if (k0Var3.f360153d == i16) {
                        k0Var3.c(dVarB);
                        z16 = true;
                        k0Var3.f360153d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        l1.f fVar;
        int i16;
        V vRemove;
        m mVarI;
        boolean z16;
        do {
            Object obj2 = m0.f360163a;
            synchronized (obj2) {
                k0 k0Var = (k0) z.h((k0) this.f360154d, z.i());
                fVar = k0Var.f360152c;
                i16 = k0Var.f360153d;
            }
            kotlin.jvm.internal.o.d(fVar);
            n1.f fVar2 = new n1.f((n1.d) fVar);
            vRemove = fVar2.remove(obj);
            n1.d dVarB = fVar2.b();
            if (kotlin.jvm.internal.o.b(dVarB, fVar)) {
                break;
            }
            synchronized (obj2) {
                k0 k0Var2 = (k0) this.f360154d;
                synchronized (z.f360214b) {
                    mVarI = z.i();
                    k0 k0Var3 = (k0) z.u(k0Var2, this, mVarI);
                    if (k0Var3.f360153d == i16) {
                        k0Var3.c(dVarB);
                        z16 = true;
                        k0Var3.f360153d++;
                    } else {
                        z16 = false;
                    }
                }
                z.m(mVarI, this);
            }
        } while (!z16);
        return vRemove;
    }

    @Override // java.util.Map
    public final int size() {
        return b().f360152c.size();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f360157g;
    }
}
