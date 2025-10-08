package wa0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f390049d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object d0Var = this.f390049d;
        if (d0Var == null) {
            synchronized (this) {
                d0Var = this.f390049d;
                if (d0Var == null) {
                    d0Var = new d0();
                    this.f390049d = d0Var;
                }
            }
        }
        return (d0) d0Var;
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
        return "provider ".concat(d0.class.getName());
    }
}
