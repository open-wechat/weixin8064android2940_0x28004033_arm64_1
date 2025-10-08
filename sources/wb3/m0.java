package wb3;

import java.util.Collections;

/* loaded from: classes.dex */
public enum m0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f390362d = null;

    m0() {
    }

    @Override // zq.q
    public Object get() {
        Object l0Var = this.f390362d;
        if (l0Var == null) {
            synchronized (this) {
                l0Var = this.f390362d;
                if (l0Var == null) {
                    l0Var = new l0();
                    this.f390362d = l0Var;
                }
            }
        }
        return (l0) l0Var;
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
        return "provider ".concat(l0.class.getName());
    }
}
