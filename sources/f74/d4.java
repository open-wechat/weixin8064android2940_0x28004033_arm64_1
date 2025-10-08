package f74;

import java.util.Collections;

/* loaded from: classes.dex */
public enum d4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f226653d = null;

    d4() {
    }

    @Override // zq.q
    public Object get() {
        Object c4Var = this.f226653d;
        if (c4Var == null) {
            synchronized (this) {
                c4Var = this.f226653d;
                if (c4Var == null) {
                    c4Var = new c4();
                    this.f226653d = c4Var;
                }
            }
        }
        return (c4) c4Var;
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
        return "provider ".concat(c4.class.getName());
    }
}
