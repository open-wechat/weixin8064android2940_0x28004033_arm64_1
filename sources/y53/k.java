package y53;

import zq.q;

/* loaded from: classes.dex */
public enum k implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f430098d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object iVar = this.f430098d;
        if (iVar == null) {
            synchronized (this) {
                iVar = this.f430098d;
                if (iVar == null) {
                    iVar = new i();
                    this.f430098d = iVar;
                }
            }
        }
        return (i) iVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return j.f430095a;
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
        return "provider ".concat(i.class.getName());
    }
}
