package gw2;

import zq.q;

/* loaded from: classes5.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256634d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f256634d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f256634d;
                if (eVar == null) {
                    eVar = new e();
                    this.f256634d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return f.f256631a;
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
        return "provider ".concat(e.class.getName());
    }
}
