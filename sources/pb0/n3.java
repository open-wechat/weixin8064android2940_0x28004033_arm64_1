package pb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326303d = null;

    n3() {
    }

    @Override // zq.q
    public Object get() {
        Object l3Var = this.f326303d;
        if (l3Var == null) {
            synchronized (this) {
                l3Var = this.f326303d;
                if (l3Var == null) {
                    l3Var = new l3();
                    this.f326303d = l3Var;
                }
            }
        }
        return (l3) l3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return m3.f326297a;
            case "onProcess":
                return Collections.EMPTY_LIST;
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
        return "provider ".concat(l3.class.getName());
    }
}
