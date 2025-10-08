package ft2;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f233510d = null;

    r0() {
    }

    @Override // zq.q
    public Object get() {
        Object q0Var = this.f233510d;
        if (q0Var == null) {
            synchronized (this) {
                q0Var = this.f233510d;
                if (q0Var == null) {
                    q0Var = new q0();
                    this.f233510d = q0Var;
                }
            }
        }
        return (q0) q0Var;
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
        return "provider ".concat(q0.class.getName());
    }
}
