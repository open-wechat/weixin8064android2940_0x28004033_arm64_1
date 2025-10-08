package x10;

import java.util.Collections;

/* loaded from: classes.dex */
public enum j0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f419380d = null;

    j0() {
    }

    @Override // zq.q
    public Object get() {
        Object i0Var = this.f419380d;
        if (i0Var == null) {
            synchronized (this) {
                i0Var = this.f419380d;
                if (i0Var == null) {
                    i0Var = new i0();
                    this.f419380d = i0Var;
                }
            }
        }
        return (i0) i0Var;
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
        return "provider ".concat(i0.class.getName());
    }
}
