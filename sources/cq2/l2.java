package cq2;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f205338d = null;

    l2() {
    }

    @Override // zq.q
    public Object get() {
        Object j2Var = this.f205338d;
        if (j2Var == null) {
            synchronized (this) {
                j2Var = this.f205338d;
                if (j2Var == null) {
                    j2Var = new j2();
                    this.f205338d = j2Var;
                }
            }
        }
        return (j2) j2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return Collections.EMPTY_LIST;
            case "onProcess":
                return k2.f205328a;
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
        return "provider ".concat(j2.class.getName());
    }
}
