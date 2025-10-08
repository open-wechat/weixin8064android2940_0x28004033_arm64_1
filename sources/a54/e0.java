package a54;

/* loaded from: classes5.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1267d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object c0Var = this.f1267d;
        if (c0Var == null) {
            synchronized (this) {
                c0Var = this.f1267d;
                if (c0Var == null) {
                    c0Var = new c0();
                    this.f1267d = c0Var;
                }
            }
        }
        return (c0) c0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d0.f1264a;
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
        return "provider ".concat(c0.class.getName());
    }
}
