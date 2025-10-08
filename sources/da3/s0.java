package da3;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum s0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209522d = null;

    s0() {
    }

    @Override // zq.q
    public Object get() {
        Object l0Var = this.f209522d;
        if (l0Var == null) {
            synchronized (this) {
                l0Var = this.f209522d;
                if (l0Var == null) {
                    l0Var = new l0();
                    this.f209522d = l0Var;
                }
            }
        }
        return (l0) l0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r0.f209511a;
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
        return Objects.equals(obj, 6) || Objects.equals(obj, 23);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l0.class.getName());
    }
}
