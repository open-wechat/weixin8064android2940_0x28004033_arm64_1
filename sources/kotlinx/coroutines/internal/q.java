package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public final class q extends e0 {

    /* renamed from: a, reason: collision with root package name */
    public final t f293165a;

    /* renamed from: b, reason: collision with root package name */
    public final t f293166b;

    /* renamed from: c, reason: collision with root package name */
    public final o f293167c;

    public q(t tVar, t tVar2, o oVar) {
        this.f293165a = tVar;
        this.f293166b = tVar2;
        this.f293167c = oVar;
    }

    @Override // kotlinx.coroutines.internal.e0
    public d a() {
        d dVar = this.f293167c.f293132a;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.o.o("atomicOp");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [kotlinx.coroutines.internal.t] */
    /* JADX WARN: Type inference failed for: r4v1, types: [kotlinx.coroutines.internal.f0] */
    @Override // kotlinx.coroutines.internal.e0
    public Object c(Object obj) {
        boolean z16;
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        }
        t tVar = (t) obj;
        o oVar = this.f293167c;
        Object objF = oVar.f(this);
        Object obj2 = u.f293177a;
        ?? r46 = this.f293166b;
        if (objF != obj2) {
            Object objE = objF != null ? a().e(objF) : a().f();
            d dVarS = r46;
            if (objE == c.f293134a) {
                dVarS = a();
            } else if (objE == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t.f293174d;
                dVarS = r46.s();
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = t.f293174d;
            while (!atomicReferenceFieldUpdater2.compareAndSet(tVar, this, dVarS) && atomicReferenceFieldUpdater2.get(tVar) == this) {
            }
            return null;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = t.f293174d;
        f0 f0VarS = r46.s();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4 = t.f293174d;
        while (true) {
            if (atomicReferenceFieldUpdater4.compareAndSet(tVar, this, f0VarS)) {
                z16 = true;
                break;
            }
            if (atomicReferenceFieldUpdater4.get(tVar) != this) {
                z16 = false;
                break;
            }
        }
        if (z16) {
            oVar.g(tVar);
            r46.j(null);
        }
        return obj2;
    }

    public final void d() {
        this.f293167c.c(this);
    }

    @Override // kotlinx.coroutines.internal.e0
    public String toString() {
        return "PrepareOp(op=" + a() + ')';
    }
}
