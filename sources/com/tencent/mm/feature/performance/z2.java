package com.tencent.mm.feature.performance;

/* loaded from: classes.dex */
public enum z2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f63841d = null;

    z2() {
    }

    @Override // zq.q
    public Object get() {
        Object r2Var = this.f63841d;
        if (r2Var == null) {
            synchronized (this) {
                r2Var = this.f63841d;
                if (r2Var == null) {
                    r2Var = new r2();
                    this.f63841d = r2Var;
                }
            }
        }
        return (r2) r2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return y2.f63831a;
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
        return "provider ".concat(r2.class.getName());
    }
}
