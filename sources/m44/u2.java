package m44;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum u2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302580d = null;

    u2() {
    }

    @Override // zq.q
    public Object get() {
        Object s2Var = this.f302580d;
        if (s2Var == null) {
            synchronized (this) {
                s2Var = this.f302580d;
                if (s2Var == null) {
                    s2Var = new s2();
                    this.f302580d = s2Var;
                }
            }
        }
        return (s2) s2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t2.f302569a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 2) || Objects.equals(obj, 3);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s2.class.getName());
    }
}
