package ia0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum i1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f268630d = null;

    i1() {
    }

    @Override // zq.q
    public Object get() {
        Object h1Var = this.f268630d;
        if (h1Var == null) {
            synchronized (this) {
                h1Var = this.f268630d;
                if (h1Var == null) {
                    h1Var = new h1();
                    this.f268630d = h1Var;
                }
            }
        }
        return (h1) h1Var;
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
        return "provider ".concat(h1.class.getName());
    }
}
