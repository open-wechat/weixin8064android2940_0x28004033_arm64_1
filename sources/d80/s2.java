package d80;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum s2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208915d = null;

    s2() {
    }

    @Override // zq.q
    public Object get() {
        Object r2Var = this.f208915d;
        if (r2Var == null) {
            synchronized (this) {
                r2Var = this.f208915d;
                if (r2Var == null) {
                    r2Var = new r2();
                    this.f208915d = r2Var;
                }
            }
        }
        return (r2) r2Var;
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
        return "provider ".concat(r2.class.getName());
    }
}
