package ti1;

import java.util.Objects;

/* loaded from: classes6.dex */
public enum r1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f364738d = null;

    r1() {
    }

    @Override // zq.q
    public Object get() {
        Object l1Var = this.f364738d;
        if (l1Var == null) {
            synchronized (this) {
                l1Var = this.f364738d;
                if (l1Var == null) {
                    l1Var = new l1();
                    this.f364738d = l1Var;
                }
            }
        }
        return (l1) l1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return p1.f364727a;
            case "onProcess":
                return q1.f364730a;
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
        return "provider ".concat(l1.class.getName());
    }
}
