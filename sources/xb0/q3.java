package xb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum q3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422118d = null;

    q3() {
    }

    @Override // zq.q
    public Object get() {
        Object p3Var = this.f422118d;
        if (p3Var == null) {
            synchronized (this) {
                p3Var = this.f422118d;
                if (p3Var == null) {
                    p3Var = new p3();
                    this.f422118d = p3Var;
                }
            }
        }
        return (p3) p3Var;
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
        return "provider ".concat(p3.class.getName());
    }
}
