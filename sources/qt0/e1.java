package qt0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f339616d = null;

    e1() {
    }

    @Override // zq.q
    public Object get() {
        Object d1Var = this.f339616d;
        if (d1Var == null) {
            synchronized (this) {
                d1Var = this.f339616d;
                if (d1Var == null) {
                    d1Var = new d1();
                    this.f339616d = d1Var;
                }
            }
        }
        return (d1) d1Var;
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
        return "provider ".concat(d1.class.getName());
    }
}
