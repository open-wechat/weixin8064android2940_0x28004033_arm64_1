package d80;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum g2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208867d = null;

    g2() {
    }

    @Override // zq.q
    public Object get() {
        Object f2Var = this.f208867d;
        if (f2Var == null) {
            synchronized (this) {
                f2Var = this.f208867d;
                if (f2Var == null) {
                    f2Var = new f2();
                    this.f208867d = f2Var;
                }
            }
        }
        return (f2) f2Var;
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
        return "provider ".concat(f2.class.getName());
    }
}
