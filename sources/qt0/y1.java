package qt0;

/* loaded from: classes5.dex */
public enum y1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f339684d = null;

    y1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f339684d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f339684d;
                if (obj == null) {
                    obj = w1.INSTANCE;
                    this.f339684d = obj;
                }
            }
        }
        return (w1) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x1.f339679a;
            case "creator":
                return w1.class;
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
        return "provider ".concat(w1.class.getName());
    }
}
