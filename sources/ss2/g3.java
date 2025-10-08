package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum g3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358667d = null;

    g3() {
    }

    @Override // zq.q
    public Object get() {
        Object f3Var = this.f358667d;
        if (f3Var == null) {
            synchronized (this) {
                f3Var = this.f358667d;
                if (f3Var == null) {
                    f3Var = new f3();
                    this.f358667d = f3Var;
                }
            }
        }
        return (f3) f3Var;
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
        return Objects.equals(obj, 112);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f3.class.getName());
    }
}
