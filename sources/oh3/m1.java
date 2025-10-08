package oh3;

import java.util.Collections;

/* loaded from: classes.dex */
public enum m1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f319771d = null;

    m1() {
    }

    @Override // zq.q
    public Object get() {
        Object l1Var = this.f319771d;
        if (l1Var == null) {
            synchronized (this) {
                l1Var = this.f319771d;
                if (l1Var == null) {
                    l1Var = new l1();
                    this.f319771d = l1Var;
                }
            }
        }
        return (l1) l1Var;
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
        return "provider ".concat(l1.class.getName());
    }
}
