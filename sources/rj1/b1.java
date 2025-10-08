package rj1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f346471d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object z0Var = this.f346471d;
        if (z0Var == null) {
            synchronized (this) {
                z0Var = this.f346471d;
                if (z0Var == null) {
                    z0Var = new z0();
                    this.f346471d = z0Var;
                }
            }
        }
        return (z0) z0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return a1.f346463a;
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
        return "provider ".concat(z0.class.getName());
    }
}
