package ur;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum p1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f375209d = null;

    p1() {
    }

    @Override // zq.q
    public Object get() {
        Object m1Var = this.f375209d;
        if (m1Var == null) {
            synchronized (this) {
                m1Var = this.f375209d;
                if (m1Var == null) {
                    m1Var = new m1();
                    this.f375209d = m1Var;
                }
            }
        }
        return (m1) m1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return n1.f375202a;
            case "onProcess":
                return o1.f375206a;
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
        return "provider ".concat(m1.class.getName());
    }
}
