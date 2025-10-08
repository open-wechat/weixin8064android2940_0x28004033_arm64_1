package d80;

import java.util.Collections;

/* loaded from: classes.dex */
public enum w1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208932d = null;

    w1() {
    }

    @Override // zq.q
    public Object get() {
        Object v1Var = this.f208932d;
        if (v1Var == null) {
            synchronized (this) {
                v1Var = this.f208932d;
                if (v1Var == null) {
                    v1Var = new v1();
                    this.f208932d = v1Var;
                }
            }
        }
        return (v1) v1Var;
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
        return "provider ".concat(v1.class.getName());
    }
}
