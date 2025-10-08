package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326045d = null;

    o3() {
    }

    @Override // zq.q
    public Object get() {
        Object n3Var = this.f326045d;
        if (n3Var == null) {
            synchronized (this) {
                n3Var = this.f326045d;
                if (n3Var == null) {
                    n3Var = new n3();
                    this.f326045d = n3Var;
                }
            }
        }
        return (n3) n3Var;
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
        return "provider ".concat(n3.class.getName());
    }
}
