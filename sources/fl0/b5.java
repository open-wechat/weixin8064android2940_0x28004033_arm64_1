package fl0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum b5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f231030d = null;

    b5() {
    }

    @Override // zq.q
    public Object get() {
        Object a5Var = this.f231030d;
        if (a5Var == null) {
            synchronized (this) {
                a5Var = this.f231030d;
                if (a5Var == null) {
                    a5Var = new a5();
                    this.f231030d = a5Var;
                }
            }
        }
        return (a5) a5Var;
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
        return "provider ".concat(a5.class.getName());
    }
}
