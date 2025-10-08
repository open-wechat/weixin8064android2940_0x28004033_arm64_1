package d43;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208135d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f208135d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f208135d;
                if (rVar == null) {
                    rVar = new r();
                    this.f208135d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return s.f208132a;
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
        return "provider ".concat(r.class.getName());
    }
}
