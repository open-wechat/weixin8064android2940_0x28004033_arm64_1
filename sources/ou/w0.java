package ou;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum w0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f322454d = null;

    w0() {
    }

    @Override // zq.q
    public Object get() {
        Object v0Var = this.f322454d;
        if (v0Var == null) {
            synchronized (this) {
                v0Var = this.f322454d;
                if (v0Var == null) {
                    v0Var = new v0();
                    this.f322454d = v0Var;
                }
            }
        }
        return (v0) v0Var;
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
        return "provider ".concat(v0.class.getName());
    }
}
