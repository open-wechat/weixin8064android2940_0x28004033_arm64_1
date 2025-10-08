package gx;

import java.util.Collections;

/* loaded from: classes.dex */
public enum d2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256688d = null;

    d2() {
    }

    @Override // zq.q
    public Object get() {
        Object c2Var = this.f256688d;
        if (c2Var == null) {
            synchronized (this) {
                c2Var = this.f256688d;
                if (c2Var == null) {
                    c2Var = new c2();
                    this.f256688d = c2Var;
                }
            }
        }
        return (c2) c2Var;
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
        return "provider ".concat(c2.class.getName());
    }
}
