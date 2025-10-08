package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum y2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358751d = null;

    y2() {
    }

    @Override // zq.q
    public Object get() {
        Object x2Var = this.f358751d;
        if (x2Var == null) {
            synchronized (this) {
                x2Var = this.f358751d;
                if (x2Var == null) {
                    x2Var = new x2();
                    this.f358751d = x2Var;
                }
            }
        }
        return (x2) x2Var;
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
        return Objects.equals(obj, 64);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(x2.class.getName());
    }
}
