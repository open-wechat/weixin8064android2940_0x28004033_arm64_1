package dw0;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum a1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f216558d = null;

    a1() {
    }

    @Override // zq.q
    public Object get() {
        Object z0Var = this.f216558d;
        if (z0Var == null) {
            synchronized (this) {
                z0Var = this.f216558d;
                if (z0Var == null) {
                    z0Var = new z0();
                    this.f216558d = z0Var;
                }
            }
        }
        return (z0) z0Var;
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
        return Objects.equals(obj, 34);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z0.class.getName());
    }
}
