package oh5;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes10.dex */
public final class m implements g, Serializable {

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f319909f = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "e");

    /* renamed from: d, reason: collision with root package name */
    public volatile di5.a f319910d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f319911e;

    public m(di5.a initializer) {
        kotlin.jvm.internal.o.g(initializer, "initializer");
        this.f319910d = initializer;
        this.f319911e = a0.f319889a;
    }

    @Override // oh5.g
    public Object getValue() {
        boolean z16;
        Object obj = this.f319911e;
        a0 a0Var = a0.f319889a;
        if (obj != a0Var) {
            return obj;
        }
        di5.a aVar = this.f319910d;
        if (aVar != null) {
            Object objInvoke = aVar.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f319909f;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, a0Var, objInvoke)) {
                    z16 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != a0Var) {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                this.f319910d = null;
                return objInvoke;
            }
        }
        return this.f319911e;
    }

    @Override // oh5.g
    public boolean isInitialized() {
        return this.f319911e != a0.f319889a;
    }

    public String toString() {
        return isInitialized() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
