package f73;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum i1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f226433d = null;

    i1() {
    }

    @Override // zq.q
    public Object get() {
        Object g1Var = this.f226433d;
        if (g1Var == null) {
            synchronized (this) {
                g1Var = this.f226433d;
                if (g1Var == null) {
                    g1Var = new g1();
                    this.f226433d = g1Var;
                }
            }
        }
        return (g1) g1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return h1.f226425a;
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
        return "provider ".concat(g1.class.getName());
    }
}
