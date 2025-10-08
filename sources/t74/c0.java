package t74;

/* loaded from: classes5.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362043d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f362043d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f362043d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f362043d = a0Var;
                }
            }
        }
        return (a0) a0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b0.f362037a;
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
        return "provider ".concat(a0.class.getName());
    }
}
