package b45;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12095d = null;

    f6() {
    }

    @Override // zq.q
    public Object get() {
        Object u5Var = this.f12095d;
        if (u5Var == null) {
            synchronized (this) {
                u5Var = this.f12095d;
                if (u5Var == null) {
                    u5Var = new u5();
                    this.f12095d = u5Var;
                }
            }
        }
        return (u5) u5Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e6.f12069a;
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
        return "provider ".concat(u5.class.getName());
    }
}
