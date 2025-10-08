package ra1;

/* loaded from: classes6.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f343801d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f343801d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f343801d;
                if (obj == null) {
                    obj = p.f343788d;
                    this.f343801d = obj;
                }
            }
        }
        return (p) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return r.f343791a;
            case "onProcess":
                return s.f343796a;
            case "creator":
                return q.class;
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
