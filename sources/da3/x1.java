package da3;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum x1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209544d = null;

    x1() {
    }

    @Override // zq.q
    public Object get() {
        Object v1Var = this.f209544d;
        if (v1Var == null) {
            synchronized (this) {
                v1Var = this.f209544d;
                if (v1Var == null) {
                    v1Var = new v1();
                    this.f209544d = v1Var;
                }
            }
        }
        return (v1) v1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w1.f209538a;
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
        return Objects.equals(obj, 6);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v1.class.getName());
    }
}
