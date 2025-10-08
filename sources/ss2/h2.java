package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum h2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358675d = null;

    h2() {
    }

    @Override // zq.q
    public Object get() {
        Object g2Var = this.f358675d;
        if (g2Var == null) {
            synchronized (this) {
                g2Var = this.f358675d;
                if (g2Var == null) {
                    g2Var = new g2();
                    this.f358675d = g2Var;
                }
            }
        }
        return (g2) g2Var;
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
        return Objects.equals(obj, 12291);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(g2.class.getName());
    }
}
