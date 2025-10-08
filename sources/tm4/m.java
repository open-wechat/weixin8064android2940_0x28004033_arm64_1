package tm4;

/* loaded from: classes5.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f365911d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f365911d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f365911d;
                if (kVar == null) {
                    kVar = new k();
                    this.f365911d = kVar;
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
                return l.f365908a;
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
