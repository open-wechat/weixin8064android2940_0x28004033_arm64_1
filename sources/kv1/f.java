package kv1;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum f implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f294240d = null;

    f() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f294240d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f294240d;
                if (dVar == null) {
                    dVar = new d();
                    this.f294240d = dVar;
                }
            }
        }
        return (d) dVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return e.f294237a;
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
        return "provider ".concat(d.class.getName());
    }
}
