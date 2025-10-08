package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum l3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326019d = null;

    l3() {
    }

    @Override // zq.q
    public Object get() {
        Object k3Var = this.f326019d;
        if (k3Var == null) {
            synchronized (this) {
                k3Var = this.f326019d;
                if (k3Var == null) {
                    k3Var = new k3();
                    this.f326019d = k3Var;
                }
            }
        }
        return (k3) k3Var;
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
        return "provider ".concat(k3.class.getName());
    }
}
