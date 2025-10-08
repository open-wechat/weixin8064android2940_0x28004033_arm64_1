package h21;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f258154d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object c0Var = this.f258154d;
        if (c0Var == null) {
            synchronized (this) {
                c0Var = this.f258154d;
                if (c0Var == null) {
                    c0Var = new c0();
                    this.f258154d = c0Var;
                }
            }
        }
        return (c0) c0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return d0.f258143a;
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
        return "provider ".concat(c0.class.getName());
    }
}
