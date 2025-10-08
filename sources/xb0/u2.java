package xb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422137d = null;

    u2() {
    }

    @Override // zq.q
    public Object get() {
        Object s2Var = this.f422137d;
        if (s2Var == null) {
            synchronized (this) {
                s2Var = this.f422137d;
                if (s2Var == null) {
                    s2Var = new s2();
                    this.f422137d = s2Var;
                }
            }
        }
        return (s2) s2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return t2.f422134a;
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
        return "provider ".concat(s2.class.getName());
    }
}
