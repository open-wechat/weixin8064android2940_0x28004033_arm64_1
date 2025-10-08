package pb0;

/* loaded from: classes5.dex */
public enum h2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326271d = null;

    h2() {
    }

    @Override // zq.q
    public Object get() {
        Object f2Var = this.f326271d;
        if (f2Var == null) {
            synchronized (this) {
                f2Var = this.f326271d;
                if (f2Var == null) {
                    f2Var = new f2();
                    this.f326271d = f2Var;
                }
            }
        }
        return (f2) f2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g2.f326263a;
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
        return "provider ".concat(f2.class.getName());
    }
}
