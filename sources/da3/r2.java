package da3;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum r2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f209519d = null;

    r2() {
    }

    @Override // zq.q
    public Object get() {
        Object o2Var = this.f209519d;
        if (o2Var == null) {
            synchronized (this) {
                o2Var = this.f209519d;
                if (o2Var == null) {
                    o2Var = new o2();
                    this.f209519d = o2Var;
                }
            }
        }
        return (o2) o2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return p2.f209498a;
            case "onProcess":
                return q2.f209509a;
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
        return "provider ".concat(o2.class.getName());
    }
}
