package sb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum b3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354285d = null;

    b3() {
    }

    @Override // zq.q
    public Object get() {
        Object a3Var = this.f354285d;
        if (a3Var == null) {
            synchronized (this) {
                a3Var = this.f354285d;
                if (a3Var == null) {
                    a3Var = new a3();
                    this.f354285d = a3Var;
                }
            }
        }
        return (a3) a3Var;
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
        return "provider ".concat(a3.class.getName());
    }
}
