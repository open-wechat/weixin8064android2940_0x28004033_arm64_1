package qt0;

/* loaded from: classes5.dex */
public enum u1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f339670d = null;

    u1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f339670d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f339670d;
                if (obj == null) {
                    obj = s1.INSTANCE;
                    this.f339670d = obj;
                }
            }
        }
        return (s1) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t1.f339664a;
            case "creator":
                return s1.class;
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
        return "provider ".concat(s1.class.getName());
    }
}
