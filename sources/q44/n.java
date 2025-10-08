package q44;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f333104d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f333104d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f333104d;
                if (kVar == null) {
                    kVar = new k();
                    this.f333104d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return l.f333100a;
            case "onProcess":
                return m.f333101a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
