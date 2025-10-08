package v80;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum k2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f380137d = null;

    k2() {
    }

    @Override // zq.q
    public Object get() {
        Object j2Var = this.f380137d;
        if (j2Var == null) {
            synchronized (this) {
                j2Var = this.f380137d;
                if (j2Var == null) {
                    j2Var = new j2();
                    this.f380137d = j2Var;
                }
            }
        }
        return (j2) j2Var;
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
        return "provider ".concat(j2.class.getName());
    }
}
