package fj1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f229678d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object n0Var = this.f229678d;
        if (n0Var == null) {
            synchronized (this) {
                n0Var = this.f229678d;
                if (n0Var == null) {
                    n0Var = new n0();
                    this.f229678d = n0Var;
                }
            }
        }
        return (n0) n0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return o0.f229673a;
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
        return "provider ".concat(n0.class.getName());
    }
}
