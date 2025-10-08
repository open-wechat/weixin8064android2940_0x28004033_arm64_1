package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum u2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358736d = null;

    u2() {
    }

    @Override // zq.q
    public Object get() {
        Object t2Var = this.f358736d;
        if (t2Var == null) {
            synchronized (this) {
                t2Var = this.f358736d;
                if (t2Var == null) {
                    t2Var = new t2();
                    this.f358736d = t2Var;
                }
            }
        }
        return (t2) t2Var;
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
        return Objects.equals(obj, 160);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t2.class.getName());
    }
}
