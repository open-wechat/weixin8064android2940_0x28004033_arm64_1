package st0;

/* loaded from: classes5.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358824d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f358824d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f358824d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f358824d = d0Var;
                }
            }
        }
        return (d0) d0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return e0.f358820a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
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
        return "provider ".concat(d0.class.getName());
    }
}
