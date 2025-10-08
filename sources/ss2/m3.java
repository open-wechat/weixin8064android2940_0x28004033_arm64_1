package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum m3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358699d = null;

    m3() {
    }

    @Override // zq.q
    public Object get() {
        Object l3Var = this.f358699d;
        if (l3Var == null) {
            synchronized (this) {
                l3Var = this.f358699d;
                if (l3Var == null) {
                    l3Var = new l3();
                    this.f358699d = l3Var;
                }
            }
        }
        return (l3) l3Var;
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
        return Objects.equals(obj, 12290);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(l3.class.getName());
    }
}
