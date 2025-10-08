package b50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum m1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12580d = null;

    m1() {
    }

    @Override // zq.q
    public Object get() {
        Object k1Var = this.f12580d;
        if (k1Var == null) {
            synchronized (this) {
                k1Var = this.f12580d;
                if (k1Var == null) {
                    k1Var = new k1();
                    this.f12580d = k1Var;
                }
            }
        }
        return (k1) k1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l1.f12577a;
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
        return Objects.equals(obj, "link_plain");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k1.class.getName());
    }
}
