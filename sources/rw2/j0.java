package rw2;

/* loaded from: classes6.dex */
public enum j0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f350334d = null;

    j0() {
    }

    @Override // zq.q
    public Object get() {
        Object g0Var = this.f350334d;
        if (g0Var == null) {
            synchronized (this) {
                g0Var = this.f350334d;
                if (g0Var == null) {
                    g0Var = new g0();
                    this.f350334d = g0Var;
                }
            }
        }
        return (g0) g0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return h0.f350329a;
            case "onProcess":
                return i0.f350330a;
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
        return "provider ".concat(g0.class.getName());
    }
}
