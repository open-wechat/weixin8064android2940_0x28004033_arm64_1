package us1;

import java.util.Collections;

/* loaded from: classes.dex */
public enum k0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375371d = null;

    k0() {
    }

    @Override // zq.q
    public Object get() {
        Object j0Var = this.f375371d;
        if (j0Var == null) {
            synchronized (this) {
                j0Var = this.f375371d;
                if (j0Var == null) {
                    j0Var = new j0();
                    this.f375371d = j0Var;
                }
            }
        }
        return (j0) j0Var;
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
        return "provider ".concat(j0.class.getName());
    }
}
