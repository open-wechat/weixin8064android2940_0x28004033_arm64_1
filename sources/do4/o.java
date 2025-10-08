package do4;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum o implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f215194d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f215194d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f215194d;
                if (nVar == null) {
                    nVar = new n();
                    this.f215194d = nVar;
                }
            }
        }
        return (n) nVar;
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
        return "provider ".concat(n.class.getName());
    }
}
