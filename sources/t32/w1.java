package t32;

import java.util.Collections;
import java.util.Objects;

/* loaded from: classes.dex */
public enum w1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f360533d = null;

    w1() {
    }

    @Override // zq.q
    public Object get() {
        Object v1Var = this.f360533d;
        if (v1Var == null) {
            synchronized (this) {
                v1Var = this.f360533d;
                if (v1Var == null) {
                    v1Var = new v1();
                    this.f360533d = v1Var;
                }
            }
        }
        return (v1) v1Var;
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
        return Objects.equals(obj, "FinderPersonalMsgSysMsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v1.class.getName());
    }
}
