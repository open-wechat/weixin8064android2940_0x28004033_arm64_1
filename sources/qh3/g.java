package qh3;

import zq.q;

/* loaded from: classes.dex */
public enum g implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f337138d = null;

    g() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f337138d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f337138d;
                if (eVar == null) {
                    eVar = new e();
                    this.f337138d = eVar;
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
                return f.f337135a;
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
        return "provider ".concat(e.class.getName());
    }
}
