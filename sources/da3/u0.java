package da3;

/* loaded from: classes5.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209532d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f209532d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f209532d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f209532d = n0Var;
                }
            }
        }
        return (n0) n0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t0.f209528a;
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
        return "provider ".concat(n0.class.getName());
    }
}
