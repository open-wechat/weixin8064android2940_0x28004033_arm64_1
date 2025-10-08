package ss2;

import java.util.Objects;

/* loaded from: classes.dex */
public enum o2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358707d = null;

    o2() {
    }

    @Override // zq.q
    public Object get() {
        Object m2Var = this.f358707d;
        if (m2Var == null) {
            synchronized (this) {
                m2Var = this.f358707d;
                if (m2Var == null) {
                    m2Var = new m2();
                    this.f358707d = m2Var;
                }
            }
        }
        return (m2) m2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return n2.f358704a;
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
        return Objects.equals(obj, 48);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(m2.class.getName());
    }
}
