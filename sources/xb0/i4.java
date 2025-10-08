package xb0;

import java.util.Collections;

/* loaded from: classes.dex */
public enum i4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422076d = null;

    i4() {
    }

    @Override // zq.q
    public Object get() {
        Object h4Var = this.f422076d;
        if (h4Var == null) {
            synchronized (this) {
                h4Var = this.f422076d;
                if (h4Var == null) {
                    h4Var = new h4();
                    this.f422076d = h4Var;
                }
            }
        }
        return (h4) h4Var;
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
        return "provider ".concat(h4.class.getName());
    }
}
