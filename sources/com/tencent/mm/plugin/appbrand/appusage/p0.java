package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes5.dex */
public enum p0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72130d = null;

    p0() {
    }

    @Override // zq.q
    public Object get() {
        Object m0Var = this.f72130d;
        if (m0Var == null) {
            synchronized (this) {
                m0Var = this.f72130d;
                if (m0Var == null) {
                    m0Var = new m0();
                    this.f72130d = m0Var;
                }
            }
        }
        return (m0) m0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return n0.f72115a;
            case "onProcess":
                return o0.f72125a;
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
        return "provider ".concat(m0.class.getName());
    }
}
