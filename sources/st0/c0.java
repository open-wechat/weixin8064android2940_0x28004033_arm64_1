package st0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358817d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object b0Var = this.f358817d;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.f358817d;
                if (b0Var == null) {
                    b0Var = new b0();
                    this.f358817d = b0Var;
                }
            }
        }
        return (b0) b0Var;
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
        return "provider ".concat(b0.class.getName());
    }
}
