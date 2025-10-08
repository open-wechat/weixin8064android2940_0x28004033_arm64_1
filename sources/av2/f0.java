package av2;

import java.util.Collections;

/* loaded from: classes.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f9613d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f9613d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f9613d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f9613d = e0Var;
                }
            }
        }
        return (e0) e0Var;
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
        return "provider ".concat(e0.class.getName());
    }
}
