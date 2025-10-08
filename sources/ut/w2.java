package ut;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum w2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375552d = null;

    w2() {
    }

    @Override // zq.q
    public Object get() {
        Object u2Var = this.f375552d;
        if (u2Var == null) {
            synchronized (this) {
                u2Var = this.f375552d;
                if (u2Var == null) {
                    u2Var = new u2();
                    this.f375552d = u2Var;
                }
            }
        }
        return (u2) u2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v2.f375543a;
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
        return Objects.equals(obj, "ChatSync");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u2.class.getName());
    }
}
