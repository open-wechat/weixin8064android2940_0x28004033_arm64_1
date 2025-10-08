package ou;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum k1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f322408d = null;

    k1() {
    }

    @Override // zq.q
    public Object get() {
        Object j1Var = this.f322408d;
        if (j1Var == null) {
            synchronized (this) {
                j1Var = this.f322408d;
                if (j1Var == null) {
                    j1Var = new j1();
                    this.f322408d = j1Var;
                }
            }
        }
        return (j1) j1Var;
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
        return "provider ".concat(j1.class.getName());
    }
}
