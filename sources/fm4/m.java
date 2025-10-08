package fm4;

import java.util.Collections;

/* loaded from: classes.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f231889d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f231889d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f231889d;
                if (lVar == null) {
                    lVar = new l();
                    this.f231889d = lVar;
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
        return "provider ".concat(l.class.getName());
    }
}
