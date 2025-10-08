package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum w2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358743d = null;

    w2() {
    }

    @Override // zq.q
    public Object get() {
        Object v2Var = this.f358743d;
        if (v2Var == null) {
            synchronized (this) {
                v2Var = this.f358743d;
                if (v2Var == null) {
                    v2Var = new v2();
                    this.f358743d = v2Var;
                }
            }
        }
        return (v2) v2Var;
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
        return Objects.equals(obj, 4160);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v2.class.getName());
    }
}
