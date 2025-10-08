package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum a3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358637d = null;

    a3() {
    }

    @Override // zq.q
    public Object get() {
        Object z2Var = this.f358637d;
        if (z2Var == null) {
            synchronized (this) {
                z2Var = this.f358637d;
                if (z2Var == null) {
                    z2Var = new z2();
                    this.f358637d = z2Var;
                }
            }
        }
        return (z2) z2Var;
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
        return Objects.equals(obj, 4352);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z2.class.getName());
    }
}
