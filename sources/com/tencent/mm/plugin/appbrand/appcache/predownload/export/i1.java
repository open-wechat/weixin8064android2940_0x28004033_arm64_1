package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

/* loaded from: classes6.dex */
public enum i1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71411d = null;

    i1() {
    }

    @Override // zq.q
    public Object get() {
        Object f1Var = this.f71411d;
        if (f1Var == null) {
            synchronized (this) {
                f1Var = this.f71411d;
                if (f1Var == null) {
                    f1Var = new f1();
                    this.f71411d = f1Var;
                }
            }
        }
        return (f1) f1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return g1.f71398a;
            case "onProcess":
                return h1.f71404a;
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
        return "provider ".concat(f1.class.getName());
    }
}
