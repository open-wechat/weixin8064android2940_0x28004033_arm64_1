package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum e3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358657d = null;

    e3() {
    }

    @Override // zq.q
    public Object get() {
        Object d3Var = this.f358657d;
        if (d3Var == null) {
            synchronized (this) {
                d3Var = this.f358657d;
                if (d3Var == null) {
                    d3Var = new d3();
                    this.f358657d = d3Var;
                }
            }
        }
        return (d3) d3Var;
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
        return Objects.equals(obj, 4176);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(d3.class.getName());
    }
}
