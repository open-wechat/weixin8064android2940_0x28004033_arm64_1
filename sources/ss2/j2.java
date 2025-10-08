package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum j2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358685d = null;

    j2() {
    }

    @Override // zq.q
    public Object get() {
        Object i2Var = this.f358685d;
        if (i2Var == null) {
            synchronized (this) {
                i2Var = this.f358685d;
                if (i2Var == null) {
                    i2Var = new i2();
                    this.f358685d = i2Var;
                }
            }
        }
        return (i2) i2Var;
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
        return Objects.equals(obj, 12292);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i2.class.getName());
    }
}
