package ox0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum k2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f322908d = null;

    k2() {
    }

    @Override // zq.q
    public Object get() {
        Object i2Var = this.f322908d;
        if (i2Var == null) {
            synchronized (this) {
                i2Var = this.f322908d;
                if (i2Var == null) {
                    i2Var = new i2();
                    this.f322908d = i2Var;
                }
            }
        }
        return (i2) i2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return j2.f322903a;
            case "creator":
                return Void.class;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return false;
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return true;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(i2.class.getName());
    }
}
