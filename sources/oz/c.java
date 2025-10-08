package oz;

import java.util.Objects;

/* loaded from: classes.dex */
public enum c implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f323167d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f323167d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f323167d;
                if (aVar == null) {
                    aVar = new a();
                    this.f323167d = aVar;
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
                return b.f323164a;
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
        return Objects.equals(obj, 2738);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a.class.getName());
    }
}
