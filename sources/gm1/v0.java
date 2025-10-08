package gm1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes5.dex */
public enum v0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f254538d = null;

    v0() {
    }

    @Override // zq.q
    public Object get() {
        Object t0Var = this.f254538d;
        if (t0Var == null) {
            synchronized (this) {
                t0Var = this.f254538d;
                if (t0Var == null) {
                    t0Var = new t0();
                    this.f254538d = t0Var;
                }
            }
        }
        return (t0) t0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return u0.f254533a;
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
        return "provider ".concat(t0.class.getName());
    }
}
