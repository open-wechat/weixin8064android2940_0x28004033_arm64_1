package b50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum v1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12608d = null;

    v1() {
    }

    @Override // zq.q
    public Object get() {
        Object t1Var = this.f12608d;
        if (t1Var == null) {
            synchronized (this) {
                t1Var = this.f12608d;
                if (t1Var == null) {
                    t1Var = new t1();
                    this.f12608d = t1Var;
                }
            }
        }
        return (t1) t1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u1.f12604a;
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
        return Objects.equals(obj, "link_revoke_qrcode") || Objects.equals(obj, "link_revoke_unbindapp");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t1.class.getName());
    }
}
