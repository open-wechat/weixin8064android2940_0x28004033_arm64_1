package xb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum r2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422126d = null;

    r2() {
    }

    @Override // zq.q
    public Object get() {
        Object q2Var = this.f422126d;
        if (q2Var == null) {
            synchronized (this) {
                q2Var = this.f422126d;
                if (q2Var == null) {
                    q2Var = new q2();
                    this.f422126d = q2Var;
                }
            }
        }
        return (q2) q2Var;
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
        return "provider ".concat(q2.class.getName());
    }
}
