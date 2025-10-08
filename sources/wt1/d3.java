package wt1;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum d3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f417075d = null;

    d3() {
    }

    @Override // zq.q
    public Object get() {
        Object c3Var = this.f417075d;
        if (c3Var == null) {
            synchronized (this) {
                c3Var = this.f417075d;
                if (c3Var == null) {
                    c3Var = new c3();
                    this.f417075d = c3Var;
                }
            }
        }
        return (c3) c3Var;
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
        return Objects.equals(obj, 175);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(c3.class.getName());
    }
}
