package pa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum r1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f326063d = null;

    r1() {
    }

    @Override // zq.q
    public Object get() {
        Object q1Var = this.f326063d;
        if (q1Var == null) {
            synchronized (this) {
                q1Var = this.f326063d;
                if (q1Var == null) {
                    q1Var = new q1();
                    this.f326063d = q1Var;
                }
            }
        }
        return (q1) q1Var;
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
        return "provider ".concat(q1.class.getName());
    }
}
