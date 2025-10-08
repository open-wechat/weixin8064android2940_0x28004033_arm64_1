package t91;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum d0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f362641d = null;

    d0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f362641d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f362641d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f362641d = a0Var;
                }
            }
        }
        return (a0) a0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return b0.f362635a;
            case "onProcess":
                return c0.f362636a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ON_SPLASH);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(a0.class.getName());
    }
}
