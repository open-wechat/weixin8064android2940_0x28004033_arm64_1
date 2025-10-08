package pb0;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum m2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326296d = null;

    m2() {
    }

    @Override // zq.q
    public Object get() {
        Object j2Var = this.f326296d;
        if (j2Var == null) {
            synchronized (this) {
                j2Var = this.f326296d;
                if (j2Var == null) {
                    j2Var = new j2();
                    this.f326296d = j2Var;
                }
            }
        }
        return (j2) j2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return k2.f326281a;
            case "onProcess":
                return l2.f326290a;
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
        return "provider ".concat(j2.class.getName());
    }
}
