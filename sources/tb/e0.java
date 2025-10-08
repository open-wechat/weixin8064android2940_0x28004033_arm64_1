package tb;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class e0 extends AbstractMap {

    /* renamed from: d, reason: collision with root package name */
    public transient Set f362907d;

    /* renamed from: e, reason: collision with root package name */
    public transient Collection f362908e;

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f362907d;
        if (set != null) {
            return set;
        }
        c cVar = new c((e) this);
        this.f362907d = cVar;
        return cVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection values() {
        Collection collection = this.f362908e;
        if (collection != null) {
            return collection;
        }
        g0 g0Var = new g0(this);
        this.f362908e = g0Var;
        return g0Var;
    }
}
