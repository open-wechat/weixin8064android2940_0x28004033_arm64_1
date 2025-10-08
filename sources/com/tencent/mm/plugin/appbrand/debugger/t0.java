package com.tencent.mm.plugin.appbrand.debugger;

/* loaded from: classes5.dex */
public enum t0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f73408d = null;

    t0() {
    }

    @Override // zq.q
    public Object get() {
        Object q0Var = this.f73408d;
        if (q0Var == null) {
            synchronized (this) {
                q0Var = this.f73408d;
                if (q0Var == null) {
                    q0Var = new q0();
                    this.f73408d = q0Var;
                }
            }
        }
        return (q0) q0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return r0.f73400a;
            case "onProcess":
                return s0.f73404a;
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
        return "provider ".concat(q0.class.getName());
    }
}
