package x10;

import java.util.Collections;

/* loaded from: classes.dex */
public enum f0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f419371d = null;

    f0() {
    }

    @Override // zq.q
    public Object get() {
        Object e0Var = this.f419371d;
        if (e0Var == null) {
            synchronized (this) {
                e0Var = this.f419371d;
                if (e0Var == null) {
                    e0Var = new e0();
                    this.f419371d = e0Var;
                }
            }
        }
        return (e0) e0Var;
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
        return "provider ".concat(e0.class.getName());
    }
}
