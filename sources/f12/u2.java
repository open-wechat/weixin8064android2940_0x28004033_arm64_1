package f12;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum u2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f225604d = null;

    u2() {
    }

    @Override // zq.q
    public Object get() {
        Object t2Var = this.f225604d;
        if (t2Var == null) {
            synchronized (this) {
                t2Var = this.f225604d;
                if (t2Var == null) {
                    t2Var = new t2();
                    this.f225604d = t2Var;
                }
            }
        }
        return (t2) t2Var;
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
        return "provider ".concat(t2.class.getName());
    }
}
