package m44;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum i2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f302516d = null;

    i2() {
    }

    @Override // zq.q
    public Object get() {
        Object t1Var = this.f302516d;
        if (t1Var == null) {
            synchronized (this) {
                t1Var = this.f302516d;
                if (t1Var == null) {
                    t1Var = new t1();
                    this.f302516d = t1Var;
                }
            }
        }
        return (t1) t1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h2.f302510a;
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
        return "provider ".concat(t1.class.getName());
    }
}
