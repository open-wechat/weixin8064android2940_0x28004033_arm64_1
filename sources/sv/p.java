package sv;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum p implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359297d = null;

    p() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f359297d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f359297d;
                if (nVar == null) {
                    nVar = new n();
                    this.f359297d = nVar;
                }
            }
        }
        return (n) nVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return o.f359294a;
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
        return "provider ".concat(n.class.getName());
    }
}
