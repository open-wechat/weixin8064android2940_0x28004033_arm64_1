package ml4;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum g0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f305828d = null;

    g0() {
    }

    @Override // zq.q
    public Object get() {
        Object f0Var = this.f305828d;
        if (f0Var == null) {
            synchronized (this) {
                f0Var = this.f305828d;
                if (f0Var == null) {
                    f0Var = new f0();
                    this.f305828d = f0Var;
                }
            }
        }
        return (f0) f0Var;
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
        return Objects.equals(obj, 3);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(f0.class.getName());
    }
}
