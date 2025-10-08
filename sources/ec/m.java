package ec;

import zq.q;

/* loaded from: classes5.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f220390d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f220390d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f220390d;
                if (kVar == null) {
                    kVar = new k();
                    this.f220390d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l.f220387a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
