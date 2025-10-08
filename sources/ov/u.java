package ov;

/* loaded from: classes.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f322603d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f322603d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f322603d;
                if (tVar == null) {
                    tVar = new t();
                    this.f322603d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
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
        return "provider ".concat(t.class.getName());
    }
}
