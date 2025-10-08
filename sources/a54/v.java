package a54;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1294d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f1294d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f1294d;
                if (tVar == null) {
                    tVar = new t();
                    this.f1294d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u.f1291a;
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
        return "provider ".concat(t.class.getName());
    }
}
