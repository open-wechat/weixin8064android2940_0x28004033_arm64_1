package k13;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f285600d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f285600d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f285600d;
                if (qVar == null) {
                    qVar = new q();
                    this.f285600d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r.f285597a;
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
        return "provider ".concat(q.class.getName());
    }
}
