package jp3;

/* loaded from: classes5.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f281806d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object m0Var = this.f281806d;
        if (m0Var == null) {
            synchronized (this) {
                m0Var = this.f281806d;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f281806d = m0Var;
                }
            }
        }
        return (m0) m0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n0.f281803a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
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
        return "provider ".concat(m0.class.getName());
    }
}
