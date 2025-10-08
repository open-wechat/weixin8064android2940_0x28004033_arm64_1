package e6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes14.dex */
public final class g extends b {

    /* renamed from: a */
    public final AtomicReferenceFieldUpdater f218939a;

    /* renamed from: b */
    public final AtomicReferenceFieldUpdater f218940b;

    /* renamed from: c */
    public final AtomicReferenceFieldUpdater f218941c;

    /* renamed from: d */
    public final AtomicReferenceFieldUpdater f218942d;

    /* renamed from: e */
    public final AtomicReferenceFieldUpdater f218943e;

    public g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f218939a = atomicReferenceFieldUpdater;
        this.f218940b = atomicReferenceFieldUpdater2;
        this.f218941c = atomicReferenceFieldUpdater3;
        this.f218942d = atomicReferenceFieldUpdater4;
        this.f218943e = atomicReferenceFieldUpdater5;
    }

    @Override // e6.b
    public boolean a(k kVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f218942d;
            if (atomicReferenceFieldUpdater.compareAndSet(kVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(kVar) == fVar);
        return false;
    }

    @Override // e6.b
    public boolean b(k kVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f218943e;
            if (atomicReferenceFieldUpdater.compareAndSet(kVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(kVar) == obj);
        return false;
    }

    @Override // e6.b
    public boolean c(k kVar, j jVar, j jVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f218941c;
            if (atomicReferenceFieldUpdater.compareAndSet(kVar, jVar, jVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(kVar) == jVar);
        return false;
    }

    @Override // e6.b
    public void d(j jVar, j jVar2) {
        this.f218940b.lazySet(jVar, jVar2);
    }

    @Override // e6.b
    public void e(j jVar, Thread thread) {
        this.f218939a.lazySet(jVar, thread);
    }
}
