package a54;

/* loaded from: classes5.dex */
public enum z implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1299d = null;

    z() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f1299d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f1299d;
                if (xVar == null) {
                    xVar = new x();
                    this.f1299d = xVar;
                }
            }
        }
        return (x) xVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y.f1296a;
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
        return "provider ".concat(x.class.getName());
    }
}
