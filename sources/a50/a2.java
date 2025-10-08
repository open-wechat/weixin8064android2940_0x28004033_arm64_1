package a50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1109d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object y1Var = this.f1109d;
        if (y1Var == null) {
            synchronized (this) {
                y1Var = this.f1109d;
                if (y1Var == null) {
                    y1Var = new y1();
                    this.f1109d = y1Var;
                }
            }
        }
        return (y1) y1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z1.f1207a;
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
        return Objects.equals(obj, "link_succeed_contact");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(y1.class.getName());
    }
}
