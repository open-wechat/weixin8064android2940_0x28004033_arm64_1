package y31;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f428957d = null;

    d1() {
    }

    @Override // zq.q
    public Object get() {
        Object b1Var = this.f428957d;
        if (b1Var == null) {
            synchronized (this) {
                b1Var = this.f428957d;
                if (b1Var == null) {
                    b1Var = new b1();
                    this.f428957d = b1Var;
                }
            }
        }
        return (b1) b1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return c1.f428952a;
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
        return "provider ".concat(b1.class.getName());
    }
}
