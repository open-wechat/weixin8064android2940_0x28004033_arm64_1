package pb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum c3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326247d = null;

    c3() {
    }

    @Override // zq.q
    public Object get() {
        Object a3Var = this.f326247d;
        if (a3Var == null) {
            synchronized (this) {
                a3Var = this.f326247d;
                if (a3Var == null) {
                    a3Var = new a3();
                    this.f326247d = a3Var;
                }
            }
        }
        return (a3) a3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return b3.f326244a;
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return "provider ".concat(a3.class.getName());
    }
}
