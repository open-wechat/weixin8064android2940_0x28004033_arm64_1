package kotlinx.coroutines.selects;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.e0;
import kotlinx.coroutines.internal.q;

/* loaded from: classes12.dex */
public final class c extends e0 {

    /* renamed from: a */
    public final q f293277a;

    public c(q qVar) {
        this.f293277a = qVar;
    }

    @Override // kotlinx.coroutines.internal.e0
    public kotlinx.coroutines.internal.d a() {
        return this.f293277a.a();
    }

    @Override // kotlinx.coroutines.internal.e0
    public Object c(Object obj) {
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.selects.SelectBuilderImpl<*>");
        }
        f fVar = (f) obj;
        q qVar = this.f293277a;
        qVar.d();
        Object objE = qVar.a().e(null);
        Object obj2 = objE == null ? qVar.f293167c : i.f293284a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f.f293281h;
        while (!atomicReferenceFieldUpdater.compareAndSet(fVar, this, obj2) && atomicReferenceFieldUpdater.get(fVar) == this) {
        }
        return objE;
    }
}
