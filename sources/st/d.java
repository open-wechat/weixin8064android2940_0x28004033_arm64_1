package st;

import java.util.Collections;
import zq.q;

/* loaded from: classes5.dex */
public enum d implements q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f358807d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f358807d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f358807d;
                if (cVar == null) {
                    cVar = new c();
                    this.f358807d = cVar;
                }
            }
        }
        return (c) cVar;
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
        return "provider ".concat(c.class.getName());
    }
}
