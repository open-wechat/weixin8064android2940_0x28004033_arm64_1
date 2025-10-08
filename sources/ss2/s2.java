package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum s2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358728d = null;

    s2() {
    }

    @Override // zq.q
    public Object get() {
        Object r2Var = this.f358728d;
        if (r2Var == null) {
            synchronized (this) {
                r2Var = this.f358728d;
                if (r2Var == null) {
                    r2Var = new r2();
                    this.f358728d = r2Var;
                }
            }
        }
        return (r2) r2Var;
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
        return Objects.equals(obj, 32);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r2.class.getName());
    }
}
