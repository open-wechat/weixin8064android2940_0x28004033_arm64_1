package kw2;

import zq.q;

/* loaded from: classes5.dex */
public enum n implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f294385d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f294385d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f294385d;
                if (lVar == null) {
                    lVar = new l();
                    this.f294385d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return m.f294382a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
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
        return "provider ".concat(l.class.getName());
    }
}
