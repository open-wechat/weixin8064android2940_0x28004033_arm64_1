package cd2;

import java.util.Objects;

/* loaded from: classes.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f23006d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f23006d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f23006d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f23006d = n0Var;
                }
            }
        }
        return (n0) n0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return o0.f23002a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "13");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n0.class.getName());
    }
}
