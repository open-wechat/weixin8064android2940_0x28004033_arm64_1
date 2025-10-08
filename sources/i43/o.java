package i43;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f266730d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object nVar = this.f266730d;
        if (nVar == null) {
            synchronized (this) {
                nVar = this.f266730d;
                if (nVar == null) {
                    nVar = new n();
                    this.f266730d = nVar;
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
