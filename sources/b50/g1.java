package b50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum g1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12563d = null;

    g1() {
    }

    @Override // zq.q
    public Object get() {
        Object e1Var = this.f12563d;
        if (e1Var == null) {
            synchronized (this) {
                e1Var = this.f12563d;
                if (e1Var == null) {
                    e1Var = new e1();
                    this.f12563d = e1Var;
                }
            }
        }
        return (e1) e1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f1.f12560a;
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
        return Objects.equals(obj, "link_history");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e1.class.getName());
    }
}
