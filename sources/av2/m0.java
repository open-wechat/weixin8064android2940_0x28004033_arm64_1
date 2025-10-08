package av2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum m0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f9628d = null;

    m0() {
    }

    @Override // zq.q
    public Object get() {
        Object l0Var = this.f9628d;
        if (l0Var == null) {
            synchronized (this) {
                l0Var = this.f9628d;
                if (l0Var == null) {
                    l0Var = new l0();
                    this.f9628d = l0Var;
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
        return Objects.equals(obj, "gamecenter");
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
