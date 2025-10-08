package go3;

/* loaded from: classes.dex */
public enum r2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f255029d = null;

    r2() {
    }

    @Override // zq.q
    public Object get() {
        Object q2Var = this.f255029d;
        if (q2Var == null) {
            synchronized (this) {
                q2Var = this.f255029d;
                if (q2Var == null) {
                    q2Var = new q2();
                    this.f255029d = q2Var;
                }
            }
        }
        return (q2) q2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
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
        return "provider ".concat(q2.class.getName());
    }
}
