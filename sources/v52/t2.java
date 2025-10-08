package v52;

import java.util.Collections;

/* loaded from: classes.dex */
public enum t2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f378657d = null;

    t2() {
    }

    @Override // zq.q
    public Object get() {
        Object s2Var = this.f378657d;
        if (s2Var == null) {
            synchronized (this) {
                s2Var = this.f378657d;
                if (s2Var == null) {
                    s2Var = new s2();
                    this.f378657d = s2Var;
                }
            }
        }
        return (s2) s2Var;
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
        return "provider ".concat(s2.class.getName());
    }
}
