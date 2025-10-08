package da3;

/* loaded from: classes5.dex */
public enum n2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209492d = null;

    n2() {
    }

    @Override // zq.q
    public Object get() {
        Object k2Var = this.f209492d;
        if (k2Var == null) {
            synchronized (this) {
                k2Var = this.f209492d;
                if (k2Var == null) {
                    k2Var = new k2();
                    this.f209492d = k2Var;
                }
            }
        }
        return (k2) k2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return l2.f209480a;
            case "onProcess":
                return m2.f209485a;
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
        return "provider ".concat(k2.class.getName());
    }
}
