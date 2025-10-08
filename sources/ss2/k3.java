package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum k3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358688d = null;

    k3() {
    }

    @Override // zq.q
    public Object get() {
        Object j3Var = this.f358688d;
        if (j3Var == null) {
            synchronized (this) {
                j3Var = this.f358688d;
                if (j3Var == null) {
                    j3Var = new j3();
                    this.f358688d = j3Var;
                }
            }
        }
        return (j3) j3Var;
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
        return Objects.equals(obj, 12289);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(j3.class.getName());
    }
}
