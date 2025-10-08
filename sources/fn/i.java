package fn;

/* loaded from: classes.dex */
public enum i implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f231910d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object gVar = this.f231910d;
        if (gVar == null) {
            synchronized (this) {
                gVar = this.f231910d;
                if (gVar == null) {
                    gVar = new g();
                    this.f231910d = gVar;
                }
            }
        }
        return (g) gVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return h.f231907a;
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
        return "provider ".concat(g.class.getName());
    }
}
