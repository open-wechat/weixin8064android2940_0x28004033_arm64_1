package h21;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f258283d = null;

    o3() {
    }

    @Override // zq.q
    public Object get() {
        Object m3Var = this.f258283d;
        if (m3Var == null) {
            synchronized (this) {
                m3Var = this.f258283d;
                if (m3Var == null) {
                    m3Var = new m3();
                    this.f258283d = m3Var;
                }
            }
        }
        return (m3) m3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n3.f258261a;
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
        return "provider ".concat(m3.class.getName());
    }
}
