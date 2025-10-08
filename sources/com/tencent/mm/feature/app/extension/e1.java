package com.tencent.mm.feature.app.extension;

/* loaded from: classes5.dex */
public enum e1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61893d = null;

    e1() {
    }

    @Override // zq.q
    public Object get() {
        Object z0Var = this.f61893d;
        if (z0Var == null) {
            synchronized (this) {
                z0Var = this.f61893d;
                if (z0Var == null) {
                    z0Var = new z0();
                    this.f61893d = z0Var;
                }
            }
        }
        return (z0) z0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return d1.f61887a;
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
        return "provider ".concat(z0.class.getName());
    }
}
