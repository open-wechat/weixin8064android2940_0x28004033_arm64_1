package t32;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f360386d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object z1Var = this.f360386d;
        if (z1Var == null) {
            synchronized (this) {
                z1Var = this.f360386d;
                if (z1Var == null) {
                    z1Var = new z1();
                    this.f360386d = z1Var;
                }
            }
        }
        return (z1) z1Var;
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
        return Objects.equals(obj, "mmfinder_globalpush_newxml");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(z1.class.getName());
    }
}
