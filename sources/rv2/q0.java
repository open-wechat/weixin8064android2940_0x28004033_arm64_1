package rv2;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum q0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f349929d = null;

    q0() {
    }

    @Override // zq.q
    public Object get() {
        Object o0Var = this.f349929d;
        if (o0Var == null) {
            synchronized (this) {
                o0Var = this.f349929d;
                if (o0Var == null) {
                    o0Var = new o0();
                    this.f349929d = o0Var;
                }
            }
        }
        return (o0) o0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return p0.f349922a;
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
        return "provider ".concat(o0.class.getName());
    }
}
