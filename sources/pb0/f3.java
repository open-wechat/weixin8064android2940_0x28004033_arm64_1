package pb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum f3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326262d = null;

    f3() {
    }

    @Override // zq.q
    public Object get() {
        Object d3Var = this.f326262d;
        if (d3Var == null) {
            synchronized (this) {
                d3Var = this.f326262d;
                if (d3Var == null) {
                    d3Var = new d3();
                    this.f326262d = d3Var;
                }
            }
        }
        return (d3) d3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return e3.f326254a;
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return "provider ".concat(d3.class.getName());
    }
}
