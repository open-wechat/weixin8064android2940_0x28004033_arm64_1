package wm4;

/* loaded from: classes.dex */
public enum u3 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f393941d = null;

    u3() {
    }

    @Override // zq.q
    public Object get() {
        Object t3Var = this.f393941d;
        if (t3Var == null) {
            synchronized (this) {
                t3Var = this.f393941d;
                if (t3Var == null) {
                    t3Var = new t3();
                    this.f393941d = t3Var;
                }
            }
        }
        return (t3) t3Var;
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
        return "provider ".concat(t3.class.getName());
    }
}
