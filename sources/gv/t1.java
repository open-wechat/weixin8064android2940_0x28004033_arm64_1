package gv;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum t1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256336d = null;

    t1() {
    }

    @Override // zq.q
    public Object get() {
        Object s1Var = this.f256336d;
        if (s1Var == null) {
            synchronized (this) {
                s1Var = this.f256336d;
                if (s1Var == null) {
                    s1Var = new s1();
                    this.f256336d = s1Var;
                }
            }
        }
        return (s1) s1Var;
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
        return "provider ".concat(s1.class.getName());
    }
}
