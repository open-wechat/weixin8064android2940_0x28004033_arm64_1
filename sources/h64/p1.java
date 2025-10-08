package h64;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum p1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259472d = null;

    p1() {
    }

    @Override // zq.q
    public Object get() {
        Object o1Var = this.f259472d;
        if (o1Var == null) {
            synchronized (this) {
                o1Var = this.f259472d;
                if (o1Var == null) {
                    o1Var = new o1();
                    this.f259472d = o1Var;
                }
            }
        }
        return (o1) o1Var;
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
        return Objects.equals(obj, "7");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(o1.class.getName());
    }
}
