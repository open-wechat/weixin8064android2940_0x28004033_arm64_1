package nx;

import java.util.Collections;

/* loaded from: classes.dex */
public enum b1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314923d = null;

    b1() {
    }

    @Override // zq.q
    public Object get() {
        Object a1Var = this.f314923d;
        if (a1Var == null) {
            synchronized (this) {
                a1Var = this.f314923d;
                if (a1Var == null) {
                    a1Var = new a1();
                    this.f314923d = a1Var;
                }
            }
        }
        return (a1) a1Var;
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
        return "provider ".concat(a1.class.getName());
    }
}
