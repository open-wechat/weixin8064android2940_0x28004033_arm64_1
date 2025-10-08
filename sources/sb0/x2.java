package sb0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum x2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354406d = null;

    x2() {
    }

    @Override // zq.q
    public Object get() {
        Object w2Var = this.f354406d;
        if (w2Var == null) {
            synchronized (this) {
                w2Var = this.f354406d;
                if (w2Var == null) {
                    w2Var = new w2();
                    this.f354406d = w2Var;
                }
            }
        }
        return (w2) w2Var;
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
        return "provider ".concat(w2.class.getName());
    }
}
