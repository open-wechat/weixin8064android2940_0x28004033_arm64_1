package rv2;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f349814d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f349814d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f349814d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f349814d = d0Var;
                }
            }
        }
        return (d0) d0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e0.f349803a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d0.class.getName());
    }
}
