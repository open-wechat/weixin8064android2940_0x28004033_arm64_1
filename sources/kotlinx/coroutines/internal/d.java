package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public abstract class d extends e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293139a = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "_consensus");
    private volatile /* synthetic */ Object _consensus = c.f293134a;

    @Override // kotlinx.coroutines.internal.e0
    public d a() {
        return this;
    }

    @Override // kotlinx.coroutines.internal.e0
    public final Object c(Object obj) {
        Object objE = this._consensus;
        if (objE == c.f293134a) {
            objE = e(i(obj));
        }
        d(obj, objE);
        return objE;
    }

    public abstract void d(Object obj, Object obj2);

    public final Object e(Object obj) {
        boolean z16;
        Object obj2 = this._consensus;
        Object obj3 = c.f293134a;
        if (obj2 != obj3) {
            return obj2;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293139a;
        while (true) {
            if (atomicReferenceFieldUpdater.compareAndSet(this, obj3, obj)) {
                z16 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != obj3) {
                z16 = false;
                break;
            }
        }
        return z16 ? obj : this._consensus;
    }

    public final Object f() {
        return this._consensus;
    }

    public long g() {
        return 0L;
    }

    public final boolean h() {
        return this._consensus != c.f293134a;
    }

    public abstract Object i(Object obj);
}
