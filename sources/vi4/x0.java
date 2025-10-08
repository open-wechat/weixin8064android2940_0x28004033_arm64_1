package vi4;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum x0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f382921d = null;

    x0() {
    }

    @Override // zq.q
    public Object get() {
        Object v0Var = this.f382921d;
        if (v0Var == null) {
            synchronized (this) {
                v0Var = this.f382921d;
                if (v0Var == null) {
                    v0Var = new v0();
                    this.f382921d = v0Var;
                }
            }
        }
        return (v0) v0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return w0.f382912a;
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
        return "provider ".concat(v0.class.getName());
    }
}
