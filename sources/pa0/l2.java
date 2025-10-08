package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326016d = null;

    l2() {
    }

    @Override // zq.q
    public Object get() {
        Object k2Var = this.f326016d;
        if (k2Var == null) {
            synchronized (this) {
                k2Var = this.f326016d;
                if (k2Var == null) {
                    k2Var = new k2();
                    this.f326016d = k2Var;
                }
            }
        }
        return (k2) k2Var;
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
        return "provider ".concat(k2.class.getName());
    }
}
