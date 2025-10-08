package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum i3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358678d = null;

    i3() {
    }

    @Override // zq.q
    public Object get() {
        Object h3Var = this.f358678d;
        if (h3Var == null) {
            synchronized (this) {
                h3Var = this.f358678d;
                if (h3Var == null) {
                    h3Var = new h3();
                    this.f358678d = h3Var;
                }
            }
        }
        return (h3) h3Var;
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
        return Objects.equals(obj, 12293);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h3.class.getName());
    }
}
