package v80;

import java.util.Collections;

/* loaded from: classes.dex */
public enum x1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f380188d = null;

    x1() {
    }

    @Override // zq.q
    public Object get() {
        Object w1Var = this.f380188d;
        if (w1Var == null) {
            synchronized (this) {
                w1Var = this.f380188d;
                if (w1Var == null) {
                    w1Var = new w1();
                    this.f380188d = w1Var;
                }
            }
        }
        return (w1) w1Var;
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
        return "provider ".concat(w1.class.getName());
    }
}
