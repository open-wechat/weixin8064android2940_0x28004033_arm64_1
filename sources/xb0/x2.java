package xb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum x2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422156d = null;

    x2() {
    }

    @Override // zq.q
    public Object get() {
        Object v2Var = this.f422156d;
        if (v2Var == null) {
            synchronized (this) {
                v2Var = this.f422156d;
                if (v2Var == null) {
                    v2Var = new v2();
                    this.f422156d = v2Var;
                }
            }
        }
        return (v2) v2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return w2.f422146a;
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
        return "provider ".concat(v2.class.getName());
    }
}
