package va3;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum m0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f380660d = null;

    m0() {
    }

    @Override // zq.q
    public Object get() {
        Object l0Var = this.f380660d;
        if (l0Var == null) {
            synchronized (this) {
                l0Var = this.f380660d;
                if (l0Var == null) {
                    l0Var = new l0();
                    this.f380660d = l0Var;
                }
            }
        }
        return (l0) l0Var;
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
        return Objects.equals(obj, "15");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l0.class.getName());
    }
}
