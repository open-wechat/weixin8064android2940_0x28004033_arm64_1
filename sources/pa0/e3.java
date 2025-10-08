package pa0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum e3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f325949d = null;

    e3() {
    }

    @Override // zq.q
    public Object get() {
        Object d3Var = this.f325949d;
        if (d3Var == null) {
            synchronized (this) {
                d3Var = this.f325949d;
                if (d3Var == null) {
                    d3Var = new d3();
                    this.f325949d = d3Var;
                }
            }
        }
        return (d3) d3Var;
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
        return "provider ".concat(d3.class.getName());
    }
}
