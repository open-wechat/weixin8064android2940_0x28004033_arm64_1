package f12;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f225469d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f225469d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f225469d;
                if (bVar == null) {
                    bVar = new b();
                    this.f225469d = bVar;
                }
            }
        }
        return (b) bVar;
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
        return "provider ".concat(b.class.getName());
    }
}
