package dz0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum b8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217083d = null;

    b8() {
    }

    @Override // zq.q
    public Object get() {
        Object a8Var = this.f217083d;
        if (a8Var == null) {
            synchronized (this) {
                a8Var = this.f217083d;
                if (a8Var == null) {
                    a8Var = new a8();
                    this.f217083d = a8Var;
                }
            }
        }
        return (a8) a8Var;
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
        return "provider ".concat(a8.class.getName());
    }
}
