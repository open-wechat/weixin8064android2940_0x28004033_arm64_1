package gb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f237059d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object t0Var = this.f237059d;
        if (t0Var == null) {
            synchronized (this) {
                t0Var = this.f237059d;
                if (t0Var == null) {
                    t0Var = new t0();
                    this.f237059d = t0Var;
                }
            }
        }
        return (t0) t0Var;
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
        return "provider ".concat(t0.class.getName());
    }
}
