package f74;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum x3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f227097d = null;

    x3() {
    }

    @Override // zq.q
    public Object get() {
        Object w3Var = this.f227097d;
        if (w3Var == null) {
            synchronized (this) {
                w3Var = this.f227097d;
                if (w3Var == null) {
                    w3Var = new w3();
                    this.f227097d = w3Var;
                }
            }
        }
        return (w3) w3Var;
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
        return "provider ".concat(w3.class.getName());
    }
}
