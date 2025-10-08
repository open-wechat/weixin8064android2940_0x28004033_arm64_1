package x34;

/* loaded from: classes6.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f419901d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f419901d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f419901d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f419901d = r0Var;
                }
            }
        }
        return (r0) r0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return s0.f419895a;
            case "onProcess":
                return t0.f419897a;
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
        return "provider ".concat(r0.class.getName());
    }
}
