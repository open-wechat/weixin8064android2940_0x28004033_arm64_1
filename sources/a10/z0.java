package a10;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum z0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f424d = null;

    z0() {
    }

    @Override // zq.q
    public Object get() {
        Object x0Var = this.f424d;
        if (x0Var == null) {
            synchronized (this) {
                x0Var = this.f424d;
                if (x0Var == null) {
                    x0Var = new x0();
                    this.f424d = x0Var;
                }
            }
        }
        return (x0) x0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return y0.f419a;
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
        return "provider ".concat(x0.class.getName());
    }
}
