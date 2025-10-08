package kk2;

/* loaded from: classes.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f290856d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f290856d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f290856d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f290856d = a0Var;
                }
            }
        }
        return (a0) a0Var;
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
        return "provider ".concat(a0.class.getName());
    }
}
