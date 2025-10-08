package com.tencent.mm.plugin.appbrand.backgroundfetch;

/* loaded from: classes5.dex */
public enum n0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72445d = null;

    n0() {
    }

    @Override // zq.q
    public Object get() {
        Object k0Var = this.f72445d;
        if (k0Var == null) {
            synchronized (this) {
                k0Var = this.f72445d;
                if (k0Var == null) {
                    k0Var = new k0();
                    this.f72445d = k0Var;
                }
            }
        }
        return (k0) k0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return l0.f72440a;
            case "onProcess":
                return m0.f72442a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(k0.class.getName());
    }
}
