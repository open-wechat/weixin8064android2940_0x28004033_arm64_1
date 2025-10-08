package xb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum a3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422024d = null;

    a3() {
    }

    @Override // zq.q
    public Object get() {
        Object y2Var = this.f422024d;
        if (y2Var == null) {
            synchronized (this) {
                y2Var = this.f422024d;
                if (y2Var == null) {
                    y2Var = new y2();
                    this.f422024d = y2Var;
                }
            }
        }
        return (y2) y2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return z2.f422165a;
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
        return "provider ".concat(y2.class.getName());
    }
}
