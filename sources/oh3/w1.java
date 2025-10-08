package oh3;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum w1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f319866d = null;

    w1() {
    }

    @Override // zq.q
    public Object get() {
        Object u1Var = this.f319866d;
        if (u1Var == null) {
            synchronized (this) {
                u1Var = this.f319866d;
                if (u1Var == null) {
                    u1Var = new u1();
                    this.f319866d = u1Var;
                }
            }
        }
        return (u1) u1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return v1.f319853a;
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
        return "provider ".concat(u1.class.getName());
    }
}
