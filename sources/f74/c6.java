package f74;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f226639d = null;

    c6() {
    }

    @Override // zq.q
    public Object get() {
        Object b6Var = this.f226639d;
        if (b6Var == null) {
            synchronized (this) {
                b6Var = this.f226639d;
                if (b6Var == null) {
                    b6Var = new b6();
                    this.f226639d = b6Var;
                }
            }
        }
        return (b6) b6Var;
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
        return "provider ".concat(b6.class.getName());
    }
}
