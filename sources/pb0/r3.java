package pb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326323d = null;

    r3() {
    }

    @Override // zq.q
    public Object get() {
        Object p3Var = this.f326323d;
        if (p3Var == null) {
            synchronized (this) {
                p3Var = this.f326323d;
                if (p3Var == null) {
                    p3Var = new p3();
                    this.f326323d = p3Var;
                }
            }
        }
        return (p3) p3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return q3.f326317a;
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
        return "provider ".concat(p3.class.getName());
    }
}
