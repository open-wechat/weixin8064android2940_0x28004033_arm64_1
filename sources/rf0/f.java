package rf0;

/* loaded from: classes.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f344884d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f344884d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f344884d;
                if (dVar == null) {
                    dVar = new d();
                    this.f344884d = dVar;
                }
            }
        }
        return (d) dVar;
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
        return "provider ".concat(d.class.getName());
    }
}
