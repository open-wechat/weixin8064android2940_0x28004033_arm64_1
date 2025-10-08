package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public abstract class p extends d {

    /* renamed from: b */
    public final t f293162b;

    /* renamed from: c */
    public t f293163c;

    public p(t tVar) {
        this.f293162b = tVar;
    }

    @Override // kotlinx.coroutines.internal.d
    public void d(Object obj, Object obj2) {
        t tVar = (t) obj;
        boolean z16 = true;
        boolean z17 = obj2 == null;
        t tVar2 = this.f293162b;
        t tVar3 = z17 ? tVar2 : this.f293163c;
        if (tVar3 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = t.f293174d;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(tVar, this, tVar3)) {
                    break;
                } else if (atomicReferenceFieldUpdater.get(tVar) != this) {
                    z16 = false;
                    break;
                }
            }
            if (z16 && z17) {
                t tVar4 = this.f293163c;
                kotlin.jvm.internal.o.d(tVar4);
                tVar2.k(tVar4);
            }
        }
    }
}
