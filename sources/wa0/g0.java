package wa0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum g0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f390055d = null;

    g0() {
    }

    @Override // zq.q
    public Object get() {
        Object f0Var = this.f390055d;
        if (f0Var == null) {
            synchronized (this) {
                f0Var = this.f390055d;
                if (f0Var == null) {
                    f0Var = new f0();
                    this.f390055d = f0Var;
                }
            }
        }
        return (f0) f0Var;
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
        return "provider ".concat(f0.class.getName());
    }
}
