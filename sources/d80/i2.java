package d80;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum i2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f208877d = null;

    i2() {
    }

    @Override // zq.q
    public Object get() {
        Object h2Var = this.f208877d;
        if (h2Var == null) {
            synchronized (this) {
                h2Var = this.f208877d;
                if (h2Var == null) {
                    h2Var = new h2();
                    this.f208877d = h2Var;
                }
            }
        }
        return (h2) h2Var;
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
        return "provider ".concat(h2.class.getName());
    }
}
