package m3;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes14.dex */
public final class g extends b {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f302084a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f302085b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f302086c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f302087d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f302088e;

    public g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        super(null);
        this.f302084a = atomicReferenceFieldUpdater;
        this.f302085b = atomicReferenceFieldUpdater2;
        this.f302086c = atomicReferenceFieldUpdater3;
        this.f302087d = atomicReferenceFieldUpdater4;
        this.f302088e = atomicReferenceFieldUpdater5;
    }

    @Override // m3.b
    public boolean a(j jVar, f fVar, f fVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f302087d;
            if (atomicReferenceFieldUpdater.compareAndSet(jVar, fVar, fVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(jVar) == fVar);
        return false;
    }

    @Override // m3.b
    public boolean b(j jVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f302088e;
            if (atomicReferenceFieldUpdater.compareAndSet(jVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(jVar) == obj);
        return false;
    }

    @Override // m3.b
    public boolean c(j jVar, i iVar, i iVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f302086c;
            if (atomicReferenceFieldUpdater.compareAndSet(jVar, iVar, iVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(jVar) == iVar);
        return false;
    }

    @Override // m3.b
    public void d(i iVar, i iVar2) {
        this.f302085b.lazySet(iVar, iVar2);
    }

    @Override // m3.b
    public void e(i iVar, Thread thread) {
        this.f302084a.lazySet(iVar, thread);
    }
}
