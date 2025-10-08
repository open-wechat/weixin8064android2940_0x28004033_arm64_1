package f74;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum k4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f226792d = null;

    k4() {
    }

    @Override // zq.q
    public Object get() {
        Object j4Var = this.f226792d;
        if (j4Var == null) {
            synchronized (this) {
                j4Var = this.f226792d;
                if (j4Var == null) {
                    j4Var = new j4();
                    this.f226792d = j4Var;
                }
            }
        }
        return (j4) j4Var;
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
        return "provider ".concat(j4.class.getName());
    }
}
