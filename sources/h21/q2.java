package h21;

/* loaded from: classes.dex */
public enum q2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f258339d = null;

    q2() {
    }

    @Override // zq.q
    public Object get() {
        Object p2Var = this.f258339d;
        if (p2Var == null) {
            synchronized (this) {
                p2Var = this.f258339d;
                if (p2Var == null) {
                    p2Var = new p2();
                    this.f258339d = p2Var;
                }
            }
        }
        return (p2) p2Var;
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
        return "provider ".concat(p2.class.getName());
    }
}
