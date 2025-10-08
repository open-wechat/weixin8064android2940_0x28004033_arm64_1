package b54;

import java.util.Collections;

/* loaded from: classes.dex */
public enum k0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12704d = null;

    k0() {
    }

    @Override // zq.q
    public Object get() {
        Object i0Var = this.f12704d;
        if (i0Var == null) {
            synchronized (this) {
                i0Var = this.f12704d;
                if (i0Var == null) {
                    i0Var = new i0();
                    this.f12704d = i0Var;
                }
            }
        }
        return (i0) i0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return j0.f12701a;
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
        return "provider ".concat(i0.class.getName());
    }
}
