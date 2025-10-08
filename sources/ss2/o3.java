package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum o3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358710d = null;

    o3() {
    }

    @Override // zq.q
    public Object get() {
        Object n3Var = this.f358710d;
        if (n3Var == null) {
            synchronized (this) {
                n3Var = this.f358710d;
                if (n3Var == null) {
                    n3Var = new n3();
                    this.f358710d = n3Var;
                }
            }
        }
        return (n3) n3Var;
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
        return Objects.equals(obj, 256);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(n3.class.getName());
    }
}
