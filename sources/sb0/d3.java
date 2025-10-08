package sb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum d3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f354296d = null;

    d3() {
    }

    @Override // zq.q
    public Object get() {
        Object c3Var = this.f354296d;
        if (c3Var == null) {
            synchronized (this) {
                c3Var = this.f354296d;
                if (c3Var == null) {
                    c3Var = new c3();
                    this.f354296d = c3Var;
                }
            }
        }
        return (c3) c3Var;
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
        return "provider ".concat(c3.class.getName());
    }
}
