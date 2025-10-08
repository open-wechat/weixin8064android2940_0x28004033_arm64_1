package v80;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum v2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f380182d = null;

    v2() {
    }

    @Override // zq.q
    public Object get() {
        Object u2Var = this.f380182d;
        if (u2Var == null) {
            synchronized (this) {
                u2Var = this.f380182d;
                if (u2Var == null) {
                    u2Var = new u2();
                    this.f380182d = u2Var;
                }
            }
        }
        return (u2) u2Var;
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
        return "provider ".concat(u2.class.getName());
    }
}
