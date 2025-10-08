package f74;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum m8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f226849d = null;

    m8() {
    }

    @Override // zq.q
    public Object get() {
        Object k8Var = this.f226849d;
        if (k8Var == null) {
            synchronized (this) {
                k8Var = this.f226849d;
                if (k8Var == null) {
                    k8Var = new k8();
                    this.f226849d = k8Var;
                }
            }
        }
        return (k8) k8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return l8.f226832a;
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
        return "provider ".concat(k8.class.getName());
    }
}
