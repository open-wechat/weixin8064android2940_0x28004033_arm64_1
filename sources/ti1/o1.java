package ti1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum o1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f364724d = null;

    o1() {
    }

    @Override // zq.q
    public Object get() {
        Object m1Var = this.f364724d;
        if (m1Var == null) {
            synchronized (this) {
                m1Var = this.f364724d;
                if (m1Var == null) {
                    m1Var = new m1();
                    this.f364724d = m1Var;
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
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n1.f364721a;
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
        return "provider ".concat(m1.class.getName());
    }
}
