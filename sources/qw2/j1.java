package qw2;

/* loaded from: classes6.dex */
public enum j1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f340616d = null;

    j1() {
    }

    @Override // zq.q
    public Object get() {
        Object g1Var = this.f340616d;
        if (g1Var == null) {
            synchronized (this) {
                g1Var = this.f340616d;
                if (g1Var == null) {
                    g1Var = new g1();
                    this.f340616d = g1Var;
                }
            }
        }
        return (g1) g1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return h1.f340609a;
            case "onProcess":
                return i1.f340611a;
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
        return "provider ".concat(g1.class.getName());
    }
}
