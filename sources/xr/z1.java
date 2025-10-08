package xr;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum z1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f427193d = null;

    z1() {
    }

    @Override // zq.q
    public Object get() {
        Object y1Var = this.f427193d;
        if (y1Var == null) {
            synchronized (this) {
                y1Var = this.f427193d;
                if (y1Var == null) {
                    y1Var = new y1();
                    this.f427193d = y1Var;
                }
            }
        }
        return (y1) y1Var;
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
        return "provider ".concat(y1.class.getName());
    }
}
