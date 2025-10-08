package b50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum s1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12597d = null;

    s1() {
    }

    @Override // zq.q
    public Object get() {
        Object q1Var = this.f12597d;
        if (q1Var == null) {
            synchronized (this) {
                q1Var = this.f12597d;
                if (q1Var == null) {
                    q1Var = new q1();
                    this.f12597d = q1Var;
                }
            }
        }
        return (q1) q1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r1.f12594a;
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
        return Objects.equals(obj, "link_revoke");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q1.class.getName());
    }
}
