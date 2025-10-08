package ss2;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum q2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f358718d = null;

    q2() {
    }

    @Override // zq.q
    public Object get() {
        Object p2Var = this.f358718d;
        if (p2Var == null) {
            synchronized (this) {
                p2Var = this.f358718d;
                if (p2Var == null) {
                    p2Var = new p2();
                    this.f358718d = p2Var;
                }
            }
        }
        return (p2) p2Var;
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
        return Objects.equals(obj, 4112);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(p2.class.getName());
    }
}
