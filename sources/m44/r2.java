package m44;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum r2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302553d = null;

    r2() {
    }

    @Override // zq.q
    public Object get() {
        Object p2Var = this.f302553d;
        if (p2Var == null) {
            synchronized (this) {
                p2Var = this.f302553d;
                if (p2Var == null) {
                    p2Var = new p2();
                    this.f302553d = p2Var;
                }
            }
        }
        return (p2) p2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return q2.f302549a;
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
        return Objects.equals(obj, 1);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p2.class.getName());
    }
}
