package xb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum i3 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422073d = null;

    i3() {
    }

    @Override // zq.q
    public Object get() {
        Object h3Var = this.f422073d;
        if (h3Var == null) {
            synchronized (this) {
                h3Var = this.f422073d;
                if (h3Var == null) {
                    h3Var = new h3();
                    this.f422073d = h3Var;
                }
            }
        }
        return (h3) h3Var;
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
        return "provider ".concat(h3.class.getName());
    }
}
