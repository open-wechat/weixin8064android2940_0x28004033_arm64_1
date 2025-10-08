package dv0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum m1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f216381d = null;

    m1() {
    }

    @Override // zq.q
    public Object get() {
        Object k1Var = this.f216381d;
        if (k1Var == null) {
            synchronized (this) {
                k1Var = this.f216381d;
                if (k1Var == null) {
                    k1Var = new k1();
                    this.f216381d = k1Var;
                }
            }
        }
        return (k1) k1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return l1.f216373a;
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
        return "provider ".concat(k1.class.getName());
    }
}
