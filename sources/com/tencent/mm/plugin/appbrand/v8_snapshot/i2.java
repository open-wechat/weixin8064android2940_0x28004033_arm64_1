package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes5.dex */
public enum i2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85486d = null;

    i2() {
    }

    @Override // zq.q
    public Object get() {
        Object f2Var = this.f85486d;
        if (f2Var == null) {
            synchronized (this) {
                f2Var = this.f85486d;
                if (f2Var == null) {
                    f2Var = new f2();
                    this.f85486d = f2Var;
                }
            }
        }
        return (f2) f2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return g2.f85464a;
            case "onProcess":
                return h2.f85480a;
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
        return "provider ".concat(f2.class.getName());
    }
}
