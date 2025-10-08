package nc0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f309776d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object a0Var = this.f309776d;
        if (a0Var == null) {
            synchronized (this) {
                a0Var = this.f309776d;
                if (a0Var == null) {
                    a0Var = new a0();
                    this.f309776d = a0Var;
                }
            }
        }
        return (a0) a0Var;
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
        return "provider ".concat(a0.class.getName());
    }
}
