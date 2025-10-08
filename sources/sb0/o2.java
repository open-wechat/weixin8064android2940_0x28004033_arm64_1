package sb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum o2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354355d = null;

    o2() {
    }

    @Override // zq.q
    public Object get() {
        Object n2Var = this.f354355d;
        if (n2Var == null) {
            synchronized (this) {
                n2Var = this.f354355d;
                if (n2Var == null) {
                    n2Var = new n2();
                    this.f354355d = n2Var;
                }
            }
        }
        return (n2) n2Var;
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
        return "provider ".concat(n2.class.getName());
    }
}
