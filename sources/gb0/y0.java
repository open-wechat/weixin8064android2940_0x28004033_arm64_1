package gb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f237068d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object x0Var = this.f237068d;
        if (x0Var == null) {
            synchronized (this) {
                x0Var = this.f237068d;
                if (x0Var == null) {
                    x0Var = new x0();
                    this.f237068d = x0Var;
                }
            }
        }
        return (x0) x0Var;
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
        return "provider ".concat(x0.class.getName());
    }
}
