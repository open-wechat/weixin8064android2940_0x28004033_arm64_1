package xb0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e4 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f422052d = null;

    e4() {
    }

    @Override // zq.q
    public Object get() {
        Object d4Var = this.f422052d;
        if (d4Var == null) {
            synchronized (this) {
                d4Var = this.f422052d;
                if (d4Var == null) {
                    d4Var = new d4();
                    this.f422052d = d4Var;
                }
            }
        }
        return (d4) d4Var;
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
        return "provider ".concat(d4.class.getName());
    }
}
