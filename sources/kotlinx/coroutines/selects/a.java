package kotlinx.coroutines.selects;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.o;
import kotlinx.coroutines.internal.t;

/* loaded from: classes12.dex */
public final class a extends kotlinx.coroutines.internal.d {

    /* renamed from: b */
    public final f f293273b;

    /* renamed from: c */
    public final kotlinx.coroutines.internal.b f293274c;

    /* renamed from: d */
    public final long f293275d;

    public a(f fVar, kotlinx.coroutines.internal.b bVar) {
        this.f293273b = fVar;
        this.f293274c = bVar;
        j jVar = i.f293288e;
        jVar.getClass();
        this.f293275d = j.f293289a.incrementAndGet(jVar);
        bVar.f293132a = this;
    }

    @Override // kotlinx.coroutines.internal.d
    public void d(Object obj, Object obj2) {
        f fVar;
        boolean z16;
        t tVarE;
        t tVarS;
        boolean z17 = false;
        boolean z18 = obj2 == null;
        Object obj3 = z18 ? null : i.f293284a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f.f293281h;
        while (true) {
            fVar = this.f293273b;
            if (atomicReferenceFieldUpdater.compareAndSet(fVar, this, obj3)) {
                z16 = true;
                break;
            } else if (atomicReferenceFieldUpdater.get(fVar) != this) {
                z16 = false;
                break;
            }
        }
        if (z16 && z18) {
            fVar.w();
        }
        o oVar = (o) this.f293274c;
        oVar.getClass();
        boolean z19 = obj2 == null;
        t tVarD = oVar.d();
        if (tVarD == null || (tVarE = oVar.e()) == null) {
            return;
        }
        if (z19) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = t.f293174d;
            tVarS = tVarE.s();
        } else {
            tVarS = tVarE;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = t.f293174d;
        while (true) {
            if (atomicReferenceFieldUpdater3.compareAndSet(tVarD, this, tVarS)) {
                z17 = true;
                break;
            } else if (atomicReferenceFieldUpdater3.get(tVarD) != this) {
                break;
            }
        }
        if (z17 && z19) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4 = t.f293174d;
            tVarE.j(null);
        }
    }

    @Override // kotlinx.coroutines.internal.d
    public long g() {
        return this.f293275d;
    }

    @Override // kotlinx.coroutines.internal.d
    public Object i(Object obj) {
        f fVar;
        Object obj2;
        boolean z16;
        if (obj == null) {
            f fVar2 = this.f293273b;
            while (true) {
                Object obj3 = fVar2._state;
                obj2 = null;
                if (obj3 == this) {
                    break;
                }
                if (!(obj3 instanceof e0)) {
                    Object obj4 = i.f293284a;
                    if (obj3 != obj4) {
                        obj2 = i.f293285b;
                        break;
                    }
                    f fVar3 = this.f293273b;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f.f293281h;
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(fVar3, obj4, this)) {
                            z16 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater.get(fVar3) != obj4) {
                            z16 = false;
                            break;
                        }
                    }
                    if (z16) {
                        break;
                    }
                } else {
                    ((e0) obj3).c(this.f293273b);
                }
            }
            if (obj2 != null) {
                return obj2;
            }
        }
        try {
            return this.f293274c.a(this);
        } catch (Throwable th6) {
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f.f293281h;
                Object obj5 = i.f293284a;
                do {
                    fVar = this.f293273b;
                    if (atomicReferenceFieldUpdater2.compareAndSet(fVar, this, obj5)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater2.get(fVar) == this);
            }
            throw th6;
        }
    }

    @Override // kotlinx.coroutines.internal.e0
    public String toString() {
        return "AtomicSelectOp(sequence=" + this.f293275d + ')';
    }
}
