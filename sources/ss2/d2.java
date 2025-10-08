package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum d2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358654d = null;

    d2() {
    }

    @Override // zq.q
    public Object get() {
        Object c2Var = this.f358654d;
        if (c2Var == null) {
            synchronized (this) {
                c2Var = this.f358654d;
                if (c2Var == null) {
                    c2Var = new c2();
                    this.f358654d = c2Var;
                }
            }
        }
        return (c2) c2Var;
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
        return Objects.equals(obj, 8192);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c2.class.getName());
    }
}
