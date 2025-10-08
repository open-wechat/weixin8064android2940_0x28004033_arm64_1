package ca1;

import java.util.Objects;

/* loaded from: classes.dex */
public enum c2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f21127d = null;

    c2() {
    }

    @Override // zq.q
    public Object get() {
        Object a2Var = this.f21127d;
        if (a2Var == null) {
            synchronized (this) {
                a2Var = this.f21127d;
                if (a2Var == null) {
                    a2Var = new a2();
                    this.f21127d = a2Var;
                }
            }
        }
        return (a2) a2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b2.f21121a;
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
        return Objects.equals(obj, "link_view_wxapp");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a2.class.getName());
    }
}
