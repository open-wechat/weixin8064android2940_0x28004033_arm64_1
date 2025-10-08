package v52;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum i5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f378512d = null;

    i5() {
    }

    @Override // zq.q
    public Object get() {
        Object g5Var = this.f378512d;
        if (g5Var == null) {
            synchronized (this) {
                g5Var = this.f378512d;
                if (g5Var == null) {
                    g5Var = new g5();
                    this.f378512d = g5Var;
                }
            }
        }
        return (g5) g5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h5.f378503a;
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
        return "provider ".concat(g5.class.getName());
    }
}
