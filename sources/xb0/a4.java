package xb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum a4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422027d = null;

    a4() {
    }

    @Override // zq.q
    public Object get() {
        Object z3Var = this.f422027d;
        if (z3Var == null) {
            synchronized (this) {
                z3Var = this.f422027d;
                if (z3Var == null) {
                    z3Var = new z3();
                    this.f422027d = z3Var;
                }
            }
        }
        return (z3) z3Var;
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
        return "provider ".concat(z3.class.getName());
    }
}
