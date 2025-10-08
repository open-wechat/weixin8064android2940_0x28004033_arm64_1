package pf3;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum m implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f326916d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f326916d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f326916d;
                if (lVar == null) {
                    lVar = new l();
                    this.f326916d = lVar;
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
