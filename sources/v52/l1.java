package v52;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f378555d = null;

    l1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f378555d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f378555d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f378555d = j1Var;
                }
            }
        }
        return (j1) j1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k1.f378535a;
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
        return "provider ".concat(j1.class.getName());
    }
}
