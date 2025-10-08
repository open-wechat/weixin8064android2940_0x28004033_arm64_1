package b50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum j1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12573d = null;

    j1() {
    }

    @Override // zq.q
    public Object get() {
        Object h1Var = this.f12573d;
        if (h1Var == null) {
            synchronized (this) {
                h1Var = this.f12573d;
                if (h1Var == null) {
                    h1Var = new h1();
                    this.f12573d = h1Var;
                }
            }
        }
        return (h1) h1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return i1.f12567a;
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
        return Objects.equals(obj, "new_link_succeed_contact");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h1.class.getName());
    }
}
