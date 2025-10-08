package h64;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259493d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object x0Var = this.f259493d;
        if (x0Var == null) {
            synchronized (this) {
                x0Var = this.f259493d;
                if (x0Var == null) {
                    x0Var = new x0();
                    this.f259493d = x0Var;
                }
            }
        }
        return (x0) x0Var;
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
        return Objects.equals(obj, "11");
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
