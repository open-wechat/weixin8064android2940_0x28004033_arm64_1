package ca1;

/* loaded from: classes5.dex */
public enum r1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21214d = null;

    r1() {
    }

    @Override // zq.q
    public Object get() {
        Object o1Var = this.f21214d;
        if (o1Var == null) {
            synchronized (this) {
                o1Var = this.f21214d;
                if (o1Var == null) {
                    o1Var = new o1();
                    this.f21214d = o1Var;
                }
            }
        }
        return (o1) o1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return p1.f21203a;
            case "onProcess":
                return q1.f21205a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(o1.class.getName());
    }
}
