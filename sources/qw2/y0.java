package qw2;

/* loaded from: classes6.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340666d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object v0Var = this.f340666d;
        if (v0Var == null) {
            synchronized (this) {
                v0Var = this.f340666d;
                if (v0Var == null) {
                    v0Var = new v0();
                    this.f340666d = v0Var;
                }
            }
        }
        return (v0) v0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return w0.f340660a;
            case "onProcess":
                return x0.f340662a;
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
        return "provider ".concat(v0.class.getName());
    }
}
