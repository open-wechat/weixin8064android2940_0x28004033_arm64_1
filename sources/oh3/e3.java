package oh3;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e3 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f319678d = null;

    e3() {
    }

    @Override // zq.q
    public Object get() {
        Object d3Var = this.f319678d;
        if (d3Var == null) {
            synchronized (this) {
                d3Var = this.f319678d;
                if (d3Var == null) {
                    d3Var = new d3();
                    this.f319678d = d3Var;
                }
            }
        }
        return (d3) d3Var;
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
        return "provider ".concat(d3.class.getName());
    }
}
