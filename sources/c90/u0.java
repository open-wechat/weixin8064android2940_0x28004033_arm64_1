package c90;

import java.util.Collections;

/* loaded from: classes.dex */
public enum u0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f20991d = null;

    u0() {
    }

    @Override // zq.q
    public Object get() {
        Object r0Var = this.f20991d;
        if (r0Var == null) {
            synchronized (this) {
                r0Var = this.f20991d;
                if (r0Var == null) {
                    r0Var = new r0();
                    this.f20991d = r0Var;
                }
            }
        }
        return (r0) r0Var;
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
        return "provider ".concat(r0.class.getName());
    }
}
