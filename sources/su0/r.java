package su0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f359016d = null;

    r() {
    }

    @Override // zq.q
    public Object get() {
        Object pVar = this.f359016d;
        if (pVar == null) {
            synchronized (this) {
                pVar = this.f359016d;
                if (pVar == null) {
                    pVar = new p();
                    this.f359016d = pVar;
                }
            }
        }
        return (p) pVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return q.f359013a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(p.class.getName());
    }
}
