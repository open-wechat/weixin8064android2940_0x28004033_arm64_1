package cr;

import java.util.Collections;

/* loaded from: classes.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f205412d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object b0Var = this.f205412d;
        if (b0Var == null) {
            synchronized (this) {
                b0Var = this.f205412d;
                if (b0Var == null) {
                    b0Var = new b0();
                    this.f205412d = b0Var;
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
