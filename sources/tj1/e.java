package tj1;

import zq.q;

/* loaded from: classes5.dex */
public enum e implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f364961d = null;

    e() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f364961d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f364961d;
                if (cVar == null) {
                    cVar = new c();
                    this.f364961d = cVar;
                }
            }
        }
        return (c) cVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d.f364958a;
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
        return "provider ".concat(c.class.getName());
    }
}
