package wb1;

import zq.q;

/* loaded from: classes5.dex */
public enum c implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f390311d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f390311d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f390311d;
                if (aVar == null) {
                    aVar = new a();
                    this.f390311d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b.f390308a;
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
        return "provider ".concat(a.class.getName());
    }
}
