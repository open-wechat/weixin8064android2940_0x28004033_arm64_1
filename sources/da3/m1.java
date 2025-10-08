package da3;

/* loaded from: classes5.dex */
public enum m1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209484d = null;

    m1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f209484d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f209484d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f209484d = j1Var;
                }
            }
        }
        return (j1) j1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return k1.f209476a;
            case "onProcess":
                return l1.f209479a;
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
        return "provider ".concat(j1.class.getName());
    }
}
