package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum q3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358721d = null;

    q3() {
    }

    @Override // zq.q
    public Object get() {
        Object p3Var = this.f358721d;
        if (p3Var == null) {
            synchronized (this) {
                p3Var = this.f358721d;
                if (p3Var == null) {
                    p3Var = new p3();
                    this.f358721d = p3Var;
                }
            }
        }
        return (p3) p3Var;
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
        return Objects.equals(obj, 16);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p3.class.getName());
    }
}
