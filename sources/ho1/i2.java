package ho1;

/* loaded from: classes5.dex */
public enum i2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f263669d = null;

    i2() {
    }

    @Override // zq.q
    public Object get() {
        Object g2Var = this.f263669d;
        if (g2Var == null) {
            synchronized (this) {
                g2Var = this.f263669d;
                if (g2Var == null) {
                    g2Var = new g2();
                    this.f263669d = g2Var;
                }
            }
        }
        return (g2) g2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h2.f263660a;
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
        return "provider ".concat(g2.class.getName());
    }
}
