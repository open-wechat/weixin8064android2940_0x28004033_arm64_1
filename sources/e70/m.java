package e70;

import zq.q;

/* loaded from: classes5.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f219487d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f219487d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f219487d;
                if (kVar == null) {
                    kVar = new k();
                    this.f219487d = kVar;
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
                return l.f219484a;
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
