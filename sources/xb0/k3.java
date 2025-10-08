package xb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum k3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422085d = null;

    k3() {
    }

    @Override // zq.q
    public Object get() {
        Object j3Var = this.f422085d;
        if (j3Var == null) {
            synchronized (this) {
                j3Var = this.f422085d;
                if (j3Var == null) {
                    j3Var = new j3();
                    this.f422085d = j3Var;
                }
            }
        }
        return (j3) j3Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
        }
        return Collections.EMPTY_LIST;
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
        return "provider ".concat(j3.class.getName());
    }
}
