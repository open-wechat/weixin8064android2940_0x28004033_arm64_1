package dz0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum q7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f217345d = null;

    q7() {
    }

    @Override // zq.q
    public Object get() {
        Object p7Var = this.f217345d;
        if (p7Var == null) {
            synchronized (this) {
                p7Var = this.f217345d;
                if (p7Var == null) {
                    p7Var = new p7();
                    this.f217345d = p7Var;
                }
            }
        }
        return (p7) p7Var;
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
        return "provider ".concat(p7.class.getName());
    }
}
