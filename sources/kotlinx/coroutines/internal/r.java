package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public class r extends o {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293169c = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_affectedNode");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293170d = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "_originalNext");
    private volatile /* synthetic */ Object _affectedNode = null;
    private volatile /* synthetic */ Object _originalNext = null;

    /* renamed from: b, reason: collision with root package name */
    public final t f293171b;

    public r(t tVar) {
        this.f293171b = tVar;
    }

    @Override // kotlinx.coroutines.internal.o
    public Object b(t tVar) {
        if (tVar == this.f293171b) {
            return n.f293159b;
        }
        return null;
    }

    @Override // kotlinx.coroutines.internal.o
    public void c(q qVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        t tVar = qVar.f293165a;
        do {
            atomicReferenceFieldUpdater = f293169c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, tVar)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        do {
            atomicReferenceFieldUpdater2 = f293170d;
            if (atomicReferenceFieldUpdater2.compareAndSet(this, null, qVar.f293166b)) {
                return;
            }
        } while (atomicReferenceFieldUpdater2.get(this) == null);
    }

    @Override // kotlinx.coroutines.internal.o
    public final t d() {
        return (t) this._affectedNode;
    }

    @Override // kotlinx.coroutines.internal.o
    public final t e() {
        return (t) this._originalNext;
    }

    public final Object h() {
        t tVar = (t) this._affectedNode;
        kotlin.jvm.internal.o.d(tVar);
        return tVar;
    }
}
