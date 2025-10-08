package xb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422159d = null;

    y3() {
    }

    @Override // zq.q
    public Object get() {
        Object x3Var = this.f422159d;
        if (x3Var == null) {
            synchronized (this) {
                x3Var = this.f422159d;
                if (x3Var == null) {
                    x3Var = new x3();
                    this.f422159d = x3Var;
                }
            }
        }
        return (x3) x3Var;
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
        return "provider ".concat(x3.class.getName());
    }
}
