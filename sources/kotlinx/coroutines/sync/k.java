package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.k3;
import kotlinx.coroutines.r;
import kotlinx.coroutines.t;
import oh5.f0;

/* loaded from: classes12.dex */
public final class k implements d {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293302a = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_state");
    volatile /* synthetic */ Object _state;

    public k(boolean z16) {
        this._state = z16 ? l.f293306d : l.f293307e;
    }

    public boolean a() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof b) {
                return ((b) obj).f293292a != l.f293305c;
            }
            if (obj instanceof h) {
                return true;
            }
            if (!(obj instanceof e0)) {
                throw new IllegalStateException(("Illegal state " + obj).toString());
            }
            ((e0) obj).c(this);
        }
    }

    public Object b(Object obj, Continuation continuation) {
        boolean zC = c(obj);
        f0 f0Var = f0.f319900a;
        if (zC) {
            return f0Var;
        }
        r rVarA = t.a(uh5.f.b(continuation));
        f fVar = new f(this, obj, rVarA);
        while (true) {
            Object obj2 = this._state;
            boolean z16 = false;
            if (obj2 instanceof b) {
                b bVar = (b) obj2;
                if (bVar.f293292a != l.f293305c) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293302a;
                    h hVar = new h(bVar.f293292a);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, hVar) && atomicReferenceFieldUpdater.get(this) == obj2) {
                    }
                } else {
                    b bVar2 = obj == null ? l.f293306d : new b(obj);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f293302a;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, bVar2)) {
                            z16 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                            break;
                        }
                    }
                    if (z16) {
                        rVarA.r(f0Var, new j(this, obj));
                        break;
                    }
                }
            } else if (obj2 instanceof h) {
                h hVar2 = (h) obj2;
                if (!(hVar2.owner != obj)) {
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                while (!hVar2.n().i(fVar, hVar2)) {
                }
                if (this._state == obj2 || !g.f293297h.compareAndSet(fVar, 0, 1)) {
                    break;
                }
                fVar = new f(this, obj, rVarA);
            } else {
                if (!(obj2 instanceof e0)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((e0) obj2).c(this);
            }
        }
        rVarA.l(new k3(fVar));
        Object objI = rVarA.i();
        uh5.a aVar = uh5.a.f373049d;
        if (objI != aVar) {
            objI = f0Var;
        }
        return objI == aVar ? objI : f0Var;
    }

    public boolean c(Object obj) {
        while (true) {
            Object obj2 = this._state;
            boolean z16 = false;
            if (obj2 instanceof b) {
                if (((b) obj2).f293292a != l.f293305c) {
                    return false;
                }
                b bVar = obj == null ? l.f293306d : new b(obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293302a;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, bVar)) {
                        z16 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (z16) {
                    return true;
                }
            } else {
                if (obj2 instanceof h) {
                    if (((h) obj2).owner != obj) {
                        return false;
                    }
                    throw new IllegalStateException(("Already locked by " + obj).toString());
                }
                if (!(obj2 instanceof e0)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                ((e0) obj2).c(this);
            }
        }
    }

    public void d(Object obj) {
        kotlinx.coroutines.internal.t tVar;
        while (true) {
            Object obj2 = this._state;
            boolean z16 = true;
            if (obj2 instanceof b) {
                if (obj == null) {
                    if (!(((b) obj2).f293292a != l.f293305c)) {
                        throw new IllegalStateException("Mutex is not locked".toString());
                    }
                } else {
                    b bVar = (b) obj2;
                    if (!(bVar.f293292a == obj)) {
                        throw new IllegalStateException(("Mutex is locked by " + bVar.f293292a + " but expected " + obj).toString());
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293302a;
                b bVar2 = l.f293307e;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, bVar2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        z16 = false;
                        break;
                    }
                }
                if (z16) {
                    return;
                }
            } else if (obj2 instanceof e0) {
                ((e0) obj2).c(this);
            } else {
                if (!(obj2 instanceof h)) {
                    throw new IllegalStateException(("Illegal state " + obj2).toString());
                }
                if (obj != null) {
                    h hVar = (h) obj2;
                    if (!(hVar.owner == obj)) {
                        throw new IllegalStateException(("Mutex is locked by " + hVar.owner + " but expected " + obj).toString());
                    }
                }
                h hVar2 = (h) obj2;
                while (true) {
                    tVar = (kotlinx.coroutines.internal.t) hVar2.l();
                    if (tVar == hVar2) {
                        tVar = null;
                        break;
                    } else if (tVar.q()) {
                        break;
                    } else {
                        ((kotlinx.coroutines.internal.f0) tVar.l()).f293142a.o();
                    }
                }
                if (tVar == null) {
                    i iVar = new i(hVar2);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f293302a;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, iVar)) {
                            break;
                        } else if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                            z16 = false;
                            break;
                        }
                    }
                    if (z16 && iVar.c(this) == null) {
                        return;
                    }
                } else {
                    g gVar = (g) tVar;
                    if (gVar.w()) {
                        Object obj3 = gVar.f293298g;
                        if (obj3 == null) {
                            obj3 = l.f293304b;
                        }
                        hVar2.owner = obj3;
                        gVar.u();
                        return;
                    }
                }
            }
        }
    }

    public String toString() {
        while (true) {
            Object obj = this._state;
            if (obj instanceof b) {
                return "Mutex[" + ((b) obj).f293292a + ']';
            }
            if (!(obj instanceof e0)) {
                if (!(obj instanceof h)) {
                    throw new IllegalStateException(("Illegal state " + obj).toString());
                }
                return "Mutex[" + ((h) obj).owner + ']';
            }
            ((e0) obj).c(this);
        }
    }
}
