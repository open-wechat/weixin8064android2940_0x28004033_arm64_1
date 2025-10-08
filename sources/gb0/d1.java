package gb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum d1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f237015d = null;

    d1() {
    }

    @Override // zq.q
    public Object get() {
        Object c1Var = this.f237015d;
        if (c1Var == null) {
            synchronized (this) {
                c1Var = this.f237015d;
                if (c1Var == null) {
                    c1Var = new c1();
                    this.f237015d = c1Var;
                }
            }
        }
        return (c1) c1Var;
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
        return "provider ".concat(c1.class.getName());
    }
}
