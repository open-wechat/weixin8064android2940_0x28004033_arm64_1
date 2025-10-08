package gb0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum j1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f237034d = null;

    j1() {
    }

    @Override // zq.q
    public Object get() {
        Object i1Var = this.f237034d;
        if (i1Var == null) {
            synchronized (this) {
                i1Var = this.f237034d;
                if (i1Var == null) {
                    i1Var = new i1();
                    this.f237034d = i1Var;
                }
            }
        }
        return (i1) i1Var;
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
        return "provider ".concat(i1.class.getName());
    }
}
