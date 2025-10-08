package c71;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f19937d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object cVar = this.f19937d;
        if (cVar == null) {
            synchronized (this) {
                cVar = this.f19937d;
                if (cVar == null) {
                    cVar = new c();
                    this.f19937d = cVar;
                }
            }
        }
        return (c) cVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e.f19932a;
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
        return "provider ".concat(c.class.getName());
    }
}
