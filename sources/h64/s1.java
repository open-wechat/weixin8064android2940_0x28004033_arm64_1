package h64;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum s1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259479d = null;

    s1() {
    }

    @Override // zq.q
    public Object get() {
        Object r1Var = this.f259479d;
        if (r1Var == null) {
            synchronized (this) {
                r1Var = this.f259479d;
                if (r1Var == null) {
                    r1Var = new r1();
                    this.f259479d = r1Var;
                }
            }
        }
        return (r1) r1Var;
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
        return Objects.equals(obj, "9");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(r1.class.getName());
    }
}
