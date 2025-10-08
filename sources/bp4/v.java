package bp4;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f17316d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f17316d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f17316d;
                if (uVar == null) {
                    uVar = new u();
                    this.f17316d = uVar;
                }
            }
        }
        return (u) uVar;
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
        return "provider ".concat(u.class.getName());
    }
}
