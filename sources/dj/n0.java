package dj;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum n0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f211854d = null;

    n0() {
    }

    @Override // zq.q
    public Object get() {
        Object k0Var = this.f211854d;
        if (k0Var == null) {
            synchronized (this) {
                k0Var = this.f211854d;
                if (k0Var == null) {
                    k0Var = new k0();
                    this.f211854d = k0Var;
                }
            }
        }
        return (k0) k0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return l0.f211848a;
            case "onProcess":
                return m0.f211849a;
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
        return "provider ".concat(k0.class.getName());
    }
}
