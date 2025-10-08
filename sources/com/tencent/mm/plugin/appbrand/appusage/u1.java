package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes6.dex */
public enum u1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72174d = null;

    u1() {
    }

    @Override // zq.q
    public Object get() {
        Object r1Var = this.f72174d;
        if (r1Var == null) {
            synchronized (this) {
                r1Var = this.f72174d;
                if (r1Var == null) {
                    r1Var = new r1();
                    this.f72174d = r1Var;
                }
            }
        }
        return (r1) r1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return s1.f72152a;
            case "onProcess":
                return t1.f72160a;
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
        return "provider ".concat(r1.class.getName());
    }
}
