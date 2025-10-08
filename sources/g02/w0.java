package g02;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f234698d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object u0Var = this.f234698d;
        if (u0Var == null) {
            synchronized (this) {
                u0Var = this.f234698d;
                if (u0Var == null) {
                    u0Var = new u0();
                    this.f234698d = u0Var;
                }
            }
        }
        return (u0) u0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return v0.f234694a;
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
        return "provider ".concat(u0.class.getName());
    }
}
