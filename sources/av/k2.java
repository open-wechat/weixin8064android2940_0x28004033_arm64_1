package av;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum k2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f9446d = null;

    k2() {
    }

    @Override // zq.q
    public Object get() {
        Object h2Var = this.f9446d;
        if (h2Var == null) {
            synchronized (this) {
                h2Var = this.f9446d;
                if (h2Var == null) {
                    h2Var = new h2();
                    this.f9446d = h2Var;
                }
            }
        }
        return (h2) h2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return i2.f9434a;
            case "onProcess":
                return j2.f9437a;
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
        return "provider ".concat(h2.class.getName());
    }
}
