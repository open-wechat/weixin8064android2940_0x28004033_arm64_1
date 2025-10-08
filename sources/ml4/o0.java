package ml4;

import java.util.Collections;

/* loaded from: classes.dex */
public enum o0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305846d = null;

    o0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f305846d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f305846d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f305846d = n0Var;
                }
            }
        }
        return (n0) n0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n0.class.getName());
    }
}
