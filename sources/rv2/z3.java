package rv2;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum z3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f350043d = null;

    z3() {
    }

    @Override // zq.q
    public Object get() {
        Object x3Var = this.f350043d;
        if (x3Var == null) {
            synchronized (this) {
                x3Var = this.f350043d;
                if (x3Var == null) {
                    x3Var = new x3();
                    this.f350043d = x3Var;
                }
            }
        }
        return (x3) x3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return y3.f350031a;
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
        return "provider ".concat(x3.class.getName());
    }
}
