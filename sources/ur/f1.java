package ur;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum f1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375181d = null;

    f1() {
    }

    @Override // zq.q
    public Object get() {
        Object c1Var = this.f375181d;
        if (c1Var == null) {
            synchronized (this) {
                c1Var = this.f375181d;
                if (c1Var == null) {
                    c1Var = new c1();
                    this.f375181d = c1Var;
                }
            }
        }
        return (c1) c1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return d1.f375173a;
            case "onProcess":
                return e1.f375178a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c1.class.getName());
    }
}
