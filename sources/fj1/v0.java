package fj1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum v0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f229690d = null;

    v0() {
    }

    @Override // zq.q
    public Object get() {
        Object s0Var = this.f229690d;
        if (s0Var == null) {
            synchronized (this) {
                s0Var = this.f229690d;
                if (s0Var == null) {
                    s0Var = new s0();
                    this.f229690d = s0Var;
                }
            }
        }
        return (s0) s0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return t0.f229685a;
            case "onProcess":
                return u0.f229686a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, cv4.a.ASYNC);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(s0.class.getName());
    }
}
