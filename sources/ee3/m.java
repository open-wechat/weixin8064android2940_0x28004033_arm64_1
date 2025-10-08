package ee3;

import java.util.Collections;
import zq.q;

/* loaded from: classes.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f220762d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f220762d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f220762d;
                if (lVar == null) {
                    lVar = new l();
                    this.f220762d = lVar;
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
