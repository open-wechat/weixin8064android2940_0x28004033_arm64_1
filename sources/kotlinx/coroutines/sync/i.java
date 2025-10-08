package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public final class i extends kotlinx.coroutines.internal.d {

    /* renamed from: b, reason: collision with root package name */
    public final h f293299b;

    public i(h hVar) {
        this.f293299b = hVar;
    }

    @Override // kotlinx.coroutines.internal.d
    public void d(Object obj, Object obj2) {
        k kVar = (k) obj;
        Object obj3 = obj2 == null ? l.f293307e : this.f293299b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f293302a;
        while (!atomicReferenceFieldUpdater.compareAndSet(kVar, this, obj3) && atomicReferenceFieldUpdater.get(kVar) == this) {
        }
    }

    @Override // kotlinx.coroutines.internal.d
    public Object i(Object obj) {
        h hVar = this.f293299b;
        if (hVar.l() == hVar) {
            return null;
        }
        return l.f293303a;
    }
}
