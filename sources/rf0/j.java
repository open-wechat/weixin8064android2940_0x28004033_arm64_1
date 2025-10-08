package rf0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f344888d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f344888d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f344888d;
                if (hVar == null) {
                    hVar = new h();
                    this.f344888d = hVar;
                }
            }
        }
        return (h) hVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return i.f344885a;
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
        return "provider ".concat(h.class.getName());
    }
}
