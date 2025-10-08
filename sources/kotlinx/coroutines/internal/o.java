package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public abstract class o extends b {
    @Override // kotlinx.coroutines.internal.b
    public final Object a(d dVar) {
        t tVar;
        boolean z16;
        while (true) {
            r rVar = (r) this;
            t tVar2 = rVar.f293171b;
            while (true) {
                Object obj = tVar2._next;
                if (!(obj instanceof e0)) {
                    tVar = (t) obj;
                    break;
                }
                e0 e0Var = (e0) obj;
                if (dVar.b(e0Var)) {
                    tVar = null;
                    break;
                }
                e0Var.c(rVar.f293171b);
            }
            Object obj2 = c.f293135b;
            if (tVar == null) {
                return obj2;
            }
            Object obj3 = tVar._next;
            if (obj3 == dVar || dVar.h()) {
                return null;
            }
            if (obj3 instanceof e0) {
                e0 e0Var2 = (e0) obj3;
                if (dVar.b(e0Var2)) {
                    return obj2;
                }
                e0Var2.c(tVar);
            } else {
                Object objB = b(tVar);
                if (objB != null) {
                    return objB;
                }
                boolean z17 = false;
                if (obj3 instanceof f0) {
                    ((f0) obj3).f293142a.o();
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    continue;
                } else {
                    q qVar = new q(tVar, (t) obj3, this);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t.f293174d;
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(tVar, obj3, qVar)) {
                            z17 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(tVar) != obj3) {
                            break;
                        }
                    }
                    if (z17) {
                        try {
                            if (qVar.c(tVar) != u.f293177a) {
                                return null;
                            }
                        } catch (Throwable th6) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = t.f293174d;
                            while (!atomicReferenceFieldUpdater2.compareAndSet(tVar, qVar, obj3) && atomicReferenceFieldUpdater2.get(tVar) == qVar) {
                            }
                            throw th6;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }

    public abstract Object b(t tVar);

    public abstract void c(q qVar);

    public abstract t d();

    public abstract t e();

    public Object f(q qVar) {
        c(qVar);
        return null;
    }

    public void g(t tVar) {
    }
}
