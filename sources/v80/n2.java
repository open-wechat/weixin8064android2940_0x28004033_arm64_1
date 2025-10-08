package v80;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum n2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f380150d = null;

    n2() {
    }

    @Override // zq.q
    public Object get() {
        Object l2Var = this.f380150d;
        if (l2Var == null) {
            synchronized (this) {
                l2Var = this.f380150d;
                if (l2Var == null) {
                    l2Var = new l2();
                    this.f380150d = l2Var;
                }
            }
        }
        return (l2) l2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return m2.f380143a;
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
        return "provider ".concat(l2.class.getName());
    }
}
