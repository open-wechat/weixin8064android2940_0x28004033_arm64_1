package bp4;

/* loaded from: classes5.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f17312d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f17312d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f17312d;
                if (pVar == null) {
                    pVar = new p();
                    this.f17312d = pVar;
                }
            }
        }
        return (p) pVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q.f17309a;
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
        return "provider ".concat(p.class.getName());
    }
}
