package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum c3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358646d = null;

    c3() {
    }

    @Override // zq.q
    public Object get() {
        Object b3Var = this.f358646d;
        if (b3Var == null) {
            synchronized (this) {
                b3Var = this.f358646d;
                if (b3Var == null) {
                    b3Var = new b3();
                    this.f358646d = b3Var;
                }
            }
        }
        return (b3) b3Var;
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
        return Objects.equals(obj, 51);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b3.class.getName());
    }
}
