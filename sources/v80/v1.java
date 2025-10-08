package v80;

import java.util.Collections;

/* loaded from: classes4.dex */
public enum v1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f380179d = null;

    v1() {
    }

    @Override // zq.q
    public Object get() {
        Object u1Var = this.f380179d;
        if (u1Var == null) {
            synchronized (this) {
                u1Var = this.f380179d;
                if (u1Var == null) {
                    u1Var = new u1();
                    this.f380179d = u1Var;
                }
            }
        }
        return (u1) u1Var;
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
        return "provider ".concat(u1.class.getName());
    }
}
