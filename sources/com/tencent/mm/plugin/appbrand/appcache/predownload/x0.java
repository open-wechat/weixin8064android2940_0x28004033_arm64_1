package com.tencent.mm.plugin.appbrand.appcache.predownload;

/* loaded from: classes5.dex */
public enum x0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71507d = null;

    x0() {
    }

    @Override // zq.q
    public Object get() {
        Object u0Var = this.f71507d;
        if (u0Var == null) {
            synchronized (this) {
                u0Var = this.f71507d;
                if (u0Var == null) {
                    u0Var = new u0();
                    this.f71507d = u0Var;
                }
            }
        }
        return (u0) u0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return v0.f71501a;
            case "onProcess":
                return w0.f71504a;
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
        return "provider ".concat(u0.class.getName());
    }
}
