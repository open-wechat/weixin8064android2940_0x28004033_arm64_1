package a50;

/* loaded from: classes.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f1115d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object z0Var = this.f1115d;
        if (z0Var == null) {
            synchronized (this) {
                z0Var = this.f1115d;
                if (z0Var == null) {
                    z0Var = new z0();
                    this.f1115d = z0Var;
                }
            }
        }
        return (z0) z0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return a1.f1106a;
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
        return "provider ".concat(z0.class.getName());
    }
}
