package gx;

import java.util.Collections;

/* loaded from: classes.dex */
public enum f2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f256697d = null;

    f2() {
    }

    @Override // zq.q
    public Object get() {
        Object e2Var = this.f256697d;
        if (e2Var == null) {
            synchronized (this) {
                e2Var = this.f256697d;
                if (e2Var == null) {
                    e2Var = new e2();
                    this.f256697d = e2Var;
                }
            }
        }
        return (e2) e2Var;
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
        return "provider ".concat(e2.class.getName());
    }
}
