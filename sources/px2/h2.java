package px2;

/* loaded from: classes6.dex */
public enum h2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f331726d = null;

    h2() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f331726d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f331726d;
                if (obj == null) {
                    obj = d2.f331713d;
                    this.f331726d = obj;
                }
            }
        }
        return (d2) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return f2.f331718a;
            case "onProcess":
                return g2.f331720a;
            case "creator":
                return e2.class;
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
        return "provider ".concat(d2.class.getName());
    }
}
