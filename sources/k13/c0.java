package k13;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f285585d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object b0Var = this.f285585d;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.f285585d;
                if (b0Var == null) {
                    b0Var = new b0();
                    this.f285585d = b0Var;
                }
            }
        }
        return (b0) b0Var;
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
        return Objects.equals(obj, "paymsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(b0.class.getName());
    }
}
