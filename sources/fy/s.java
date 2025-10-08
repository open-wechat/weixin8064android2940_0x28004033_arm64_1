package fy;

/* loaded from: classes.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f234025d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f234025d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f234025d;
                if (rVar == null) {
                    rVar = new r();
                    this.f234025d = rVar;
                }
            }
        }
        return (r) rVar;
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
        return "provider ".concat(r.class.getName());
    }
}
