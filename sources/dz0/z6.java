package dz0;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum z6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217548d = null;

    z6() {
    }

    @Override // zq.q
    public Object get() {
        Object w6Var = this.f217548d;
        if (w6Var == null) {
            synchronized (this) {
                w6Var = this.f217548d;
                if (w6Var == null) {
                    w6Var = new w6();
                    this.f217548d = w6Var;
                }
            }
        }
        return (w6) w6Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return x6.f217509a;
            case "onProcess":
                return y6.f217529a;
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
        return "provider ".concat(w6.class.getName());
    }
}
