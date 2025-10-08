package a50;

import java.util.Objects;

/* loaded from: classes.dex */
public enum j2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f1153d = null;

    j2() {
    }

    @Override // zq.q
    public Object get() {
        Object h2Var = this.f1153d;
        if (h2Var == null) {
            synchronized (this) {
                h2Var = this.f1153d;
                if (h2Var == null) {
                    h2Var = new h2();
                    this.f1153d = h2Var;
                }
            }
        }
        return (h2) h2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return i2.f1147a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, Integer.valueOf(p61.h.CTRL_INDEX));
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(h2.class.getName());
    }
}
