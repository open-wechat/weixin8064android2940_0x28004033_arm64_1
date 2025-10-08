package xp4;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f426084d = null;

    o1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f426084d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f426084d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f426084d = j1Var;
                }
            }
        }
        return (j1) j1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return n1.f426062a;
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
        return "provider ".concat(j1.class.getName());
    }
}
