package com.tencent.mm.feature.app.extension;

/* loaded from: classes5.dex */
public enum v0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61925d = null;

    v0() {
    }

    @Override // zq.q
    public Object get() {
        Object t0Var = this.f61925d;
        if (t0Var == null) {
            synchronized (this) {
                t0Var = this.f61925d;
                if (t0Var == null) {
                    t0Var = new t0();
                    this.f61925d = t0Var;
                }
            }
        }
        return (t0) t0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u0.f61922a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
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
        return "provider ".concat(t0.class.getName());
    }
}
