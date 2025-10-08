package xr2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f427269d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object o0Var = this.f427269d;
        if (o0Var == null) {
            synchronized (this) {
                o0Var = this.f427269d;
                if (o0Var == null) {
                    o0Var = new o0();
                    this.f427269d = o0Var;
                }
            }
        }
        return (o0) o0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return Collections.EMPTY_LIST;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 5);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o0.class.getName());
    }
}
