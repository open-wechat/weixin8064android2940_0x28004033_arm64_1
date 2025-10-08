package h90;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum c implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f260059d = null;

    c() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f260059d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f260059d;
                if (aVar == null) {
                    aVar = new a();
                    this.f260059d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return b.f260056a;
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
        return "provider ".concat(a.class.getName());
    }
}
