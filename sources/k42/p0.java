package k42;

import java.util.Collections;

/* loaded from: classes.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f286224d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object o0Var = this.f286224d;
        if (o0Var == null) {
            synchronized (this) {
                o0Var = this.f286224d;
                if (o0Var == null) {
                    o0Var = new o0();
                    this.f286224d = o0Var;
                }
            }
        }
        return (o0) o0Var;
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
        return "provider ".concat(o0.class.getName());
    }
}
