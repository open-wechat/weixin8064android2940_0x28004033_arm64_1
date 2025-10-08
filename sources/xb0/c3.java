package xb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422037d = null;

    c3() {
    }

    @Override // zq.q
    public Object get() {
        Object b3Var = this.f422037d;
        if (b3Var == null) {
            synchronized (this) {
                b3Var = this.f422037d;
                if (b3Var == null) {
                    b3Var = new b3();
                    this.f422037d = b3Var;
                }
            }
        }
        return (b3) b3Var;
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
        return "provider ".concat(b3.class.getName());
    }
}
