package ha4;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum h0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f260300d = null;

    h0() {
    }

    @Override // zq.q
    public Object get() {
        Object b0Var = this.f260300d;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.f260300d;
                if (b0Var == null) {
                    b0Var = new b0();
                    this.f260300d = b0Var;
                }
            }
        }
        return (b0) b0Var;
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
        return "provider ".concat(b0.class.getName());
    }
}
