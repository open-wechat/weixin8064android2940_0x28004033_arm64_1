package rw2;

/* loaded from: classes6.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f350320d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object b0Var = this.f350320d;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.f350320d;
                if (b0Var == null) {
                    b0Var = new b0();
                    this.f350320d = b0Var;
                }
            }
        }
        return (b0) b0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return c0.f350314a;
            case "onProcess":
                return d0.f350317a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(b0.class.getName());
    }
}
