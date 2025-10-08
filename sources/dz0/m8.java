package dz0;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum m8 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217281d = null;

    m8() {
    }

    @Override // zq.q
    public Object get() {
        Object l8Var = this.f217281d;
        if (l8Var == null) {
            synchronized (this) {
                l8Var = this.f217281d;
                if (l8Var == null) {
                    l8Var = new l8();
                    this.f217281d = l8Var;
                }
            }
        }
        return (l8) l8Var;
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
        return "provider ".concat(l8.class.getName());
    }
}
