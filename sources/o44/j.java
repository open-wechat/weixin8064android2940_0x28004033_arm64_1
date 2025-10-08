package o44;

/* loaded from: classes5.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f316488d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f316488d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f316488d;
                if (hVar == null) {
                    hVar = new h();
                    this.f316488d = hVar;
                }
            }
        }
        return (h) hVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return i.f316485a;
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
        return "provider ".concat(h.class.getName());
    }
}
