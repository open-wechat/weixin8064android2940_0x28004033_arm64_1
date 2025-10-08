package qt0;

/* loaded from: classes5.dex */
public enum k1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f339637d = null;

    k1() {
    }

    @Override // zq.q
    public Object get() {
        Object i1Var = this.f339637d;
        if (i1Var == null) {
            synchronized (this) {
                i1Var = this.f339637d;
                if (i1Var == null) {
                    i1Var = new i1();
                    this.f339637d = i1Var;
                }
            }
        }
        return (i1) i1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j1.f339631a;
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
        return "provider ".concat(i1.class.getName());
    }
}
