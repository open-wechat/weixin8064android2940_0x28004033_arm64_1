package f91;

/* loaded from: classes6.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f227473d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f227473d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f227473d;
                if (obj == null) {
                    obj = h.f227468d;
                    this.f227473d = obj;
                }
            }
        }
        return (h) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return j.f227469a;
            case "onProcess":
                return k.f227470a;
            case "creator":
                return i.class;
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
