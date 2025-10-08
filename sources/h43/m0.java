package h43;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum m0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259026d = null;

    m0() {
    }

    @Override // zq.q
    public Object get() {
        Object k0Var = this.f259026d;
        if (k0Var == null) {
            synchronized (this) {
                k0Var = this.f259026d;
                if (k0Var == null) {
                    k0Var = new k0();
                    this.f259026d = k0Var;
                }
            }
        }
        return (k0) k0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return l0.f259023a;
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
        return "provider ".concat(k0.class.getName());
    }
}
