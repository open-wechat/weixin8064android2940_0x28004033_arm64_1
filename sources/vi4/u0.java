package vi4;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f382905d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f382905d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f382905d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f382905d = r0Var;
                }
            }
        }
        return (r0) r0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return s0.f382897a;
            case "onProcess":
                return t0.f382899a;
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
        return "provider ".concat(r0.class.getName());
    }
}
