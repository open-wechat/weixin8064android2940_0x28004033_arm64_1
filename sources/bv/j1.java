package bv;

import java.util.Collections;

/* loaded from: classes.dex */
public enum j1 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f18194d = null;

    j1() {
    }

    @Override // zq.q
    public Object get() {
        Object i1Var = this.f18194d;
        if (i1Var == null) {
            synchronized (this) {
                i1Var = this.f18194d;
                if (i1Var == null) {
                    i1Var = new i1();
                    this.f18194d = i1Var;
                }
            }
        }
        return (i1) i1Var;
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
        return "provider ".concat(i1.class.getName());
    }
}
