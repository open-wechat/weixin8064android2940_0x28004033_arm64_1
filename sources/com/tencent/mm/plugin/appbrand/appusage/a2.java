package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes5.dex */
public enum a2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71977d = null;

    a2() {
    }

    @Override // zq.q
    public Object get() {
        Object v1Var = this.f71977d;
        if (v1Var == null) {
            synchronized (this) {
                v1Var = this.f71977d;
                if (v1Var == null) {
                    v1Var = new v1();
                    this.f71977d = v1Var;
                }
            }
        }
        return (v1) v1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return y1.f72249a;
            case "onProcess":
                return z1.f72256a;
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
        return "provider ".concat(v1.class.getName());
    }
}
