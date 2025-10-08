package v52;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum g1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f378473d = null;

    g1() {
    }

    @Override // zq.q
    public Object get() {
        Object f1Var = this.f378473d;
        if (f1Var == null) {
            synchronized (this) {
                f1Var = this.f378473d;
                if (f1Var == null) {
                    f1Var = new f1();
                    this.f378473d = f1Var;
                }
            }
        }
        return (f1) f1Var;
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
        return "provider ".concat(f1.class.getName());
    }
}
