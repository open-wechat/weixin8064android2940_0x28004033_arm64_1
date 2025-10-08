package com.tencent.mm.plugin.appbrand.backgroundfetch;

/* loaded from: classes5.dex */
public enum j0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72427d = null;

    j0() {
    }

    @Override // zq.q
    public Object get() {
        Object g0Var = this.f72427d;
        if (g0Var == null) {
            synchronized (this) {
                g0Var = this.f72427d;
                if (g0Var == null) {
                    g0Var = new g0();
                    this.f72427d = g0Var;
                }
            }
        }
        return (g0) g0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return h0.f72421a;
            case "onProcess":
                return i0.f72423a;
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
        return "provider ".concat(g0.class.getName());
    }
}
