package ia0;

import java.util.Collections;

/* loaded from: classes5.dex */
public enum a1 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f268603d = null;

    a1() {
    }

    @Override // zq.q
    public Object get() {
        Object z0Var = this.f268603d;
        if (z0Var == null) {
            synchronized (this) {
                z0Var = this.f268603d;
                if (z0Var == null) {
                    z0Var = new z0();
                    this.f268603d = z0Var;
                }
            }
        }
        return (z0) z0Var;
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
        return "provider ".concat(z0.class.getName());
    }
}
