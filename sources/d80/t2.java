package d80;

import java.util.Collections;

/* loaded from: classes.dex */
public enum t2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208920d = null;

    t2() {
    }

    @Override // zq.q
    public Object get() {
        Object p2Var = this.f208920d;
        if (p2Var == null) {
            synchronized (this) {
                p2Var = this.f208920d;
                if (p2Var == null) {
                    p2Var = new p2();
                    this.f208920d = p2Var;
                }
            }
        }
        return (p2) p2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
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
        return "provider ".concat(p2.class.getName());
    }
}
