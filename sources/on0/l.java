package on0;

import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes10.dex */
public class l extends f {
    @Override // rj.j
    public Map l() {
        return null;
    }

    @Override // on0.f
    public Object m() {
        return null;
    }

    @Override // on0.f
    public Object q(Object obj, Object obj2) {
        return new k(obj2);
    }

    @Override // on0.f
    public Object r(Object obj, Object obj2) {
        return obj2;
    }

    @Override // on0.f
    public Object s(Object obj) {
        k kVar = (k) obj;
        if (kVar == null) {
            return null;
        }
        Object obj2 = kVar.f321085a;
        if (obj2 != null) {
            return obj2;
        }
        WeakReference weakReference = kVar.f321086b;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // rj.j
    public Collection values() {
        return null;
    }
}
