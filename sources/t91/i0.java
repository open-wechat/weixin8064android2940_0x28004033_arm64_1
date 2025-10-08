package t91;

/* loaded from: classes5.dex */
public enum i0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362650d = null;

    i0() {
    }

    @Override // zq.q
    public Object get() {
        Object f0Var = this.f362650d;
        if (f0Var == null) {
            synchronized (this) {
                f0Var = this.f362650d;
                if (f0Var == null) {
                    f0Var = new f0();
                    this.f362650d = f0Var;
                }
            }
        }
        return (f0) f0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return g0.f362644a;
            case "onProcess":
                return h0.f362647a;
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
        return "provider ".concat(f0.class.getName());
    }
}
