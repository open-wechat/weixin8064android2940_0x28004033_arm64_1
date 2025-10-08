package dz0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum y7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217532d = null;

    y7() {
    }

    @Override // zq.q
    public Object get() {
        Object x7Var = this.f217532d;
        if (x7Var == null) {
            synchronized (this) {
                x7Var = this.f217532d;
                if (x7Var == null) {
                    x7Var = new x7();
                    this.f217532d = x7Var;
                }
            }
        }
        return (x7) x7Var;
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
        return "provider ".concat(x7.class.getName());
    }
}
