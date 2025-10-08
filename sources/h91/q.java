package h91;

/* loaded from: classes6.dex */
public enum q implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f260148d = null;

    q() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f260148d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f260148d;
                if (nVar == null) {
                    nVar = new n();
                    this.f260148d = nVar;
                }
            }
        }
        return (n) nVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return o.f260144a;
            case "onProcess":
                return p.f260145a;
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
        return "provider ".concat(n.class.getName());
    }
}
