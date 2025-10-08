package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum f2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358664d = null;

    f2() {
    }

    @Override // zq.q
    public Object get() {
        Object e2Var = this.f358664d;
        if (e2Var == null) {
            synchronized (this) {
                e2Var = this.f358664d;
                if (e2Var == null) {
                    e2Var = new e2();
                    this.f358664d = e2Var;
                }
            }
        }
        return (e2) e2Var;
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
        return Objects.equals(obj, 12294);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(e2.class.getName());
    }
}
