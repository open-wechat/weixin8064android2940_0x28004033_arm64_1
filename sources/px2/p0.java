package px2;

/* loaded from: classes6.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f331771d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f331771d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f331771d;
                if (obj == null) {
                    obj = l0.f331752d;
                    this.f331771d = obj;
                }
            }
        }
        return (l0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return n0.f331766a;
            case "onProcess":
                return o0.f331767a;
            case "creator":
                return m0.class;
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
        return "provider ".concat(l0.class.getName());
    }
}
