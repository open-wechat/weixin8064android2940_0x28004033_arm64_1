package qt0;

/* loaded from: classes5.dex */
public enum h1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f339626d = null;

    h1() {
    }

    @Override // zq.q
    public Object get() {
        Object f1Var = this.f339626d;
        if (f1Var == null) {
            synchronized (this) {
                f1Var = this.f339626d;
                if (f1Var == null) {
                    f1Var = new f1();
                    this.f339626d = f1Var;
                }
            }
        }
        return (f1) f1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return g1.f339622a;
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
        return "provider ".concat(f1.class.getName());
    }
}
