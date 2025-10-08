package xb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum w3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422149d = null;

    w3() {
    }

    @Override // zq.q
    public Object get() {
        Object v3Var = this.f422149d;
        if (v3Var == null) {
            synchronized (this) {
                v3Var = this.f422149d;
                if (v3Var == null) {
                    v3Var = new v3();
                    this.f422149d = v3Var;
                }
            }
        }
        return (v3) v3Var;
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
        return "provider ".concat(v3.class.getName());
    }
}
