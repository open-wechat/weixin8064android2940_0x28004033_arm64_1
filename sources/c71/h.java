package c71;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f19942d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object dVar = this.f19942d;
        if (dVar == null) {
            synchronized (this) {
                dVar = this.f19942d;
                if (dVar == null) {
                    dVar = new d();
                    this.f19942d = dVar;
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
                return g.f19938a;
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
