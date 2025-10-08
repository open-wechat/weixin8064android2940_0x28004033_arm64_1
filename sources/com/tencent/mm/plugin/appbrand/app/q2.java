package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum q2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70894d = null;

    q2() {
    }

    @Override // zq.q
    public Object get() {
        Object n2Var = this.f70894d;
        if (n2Var == null) {
            synchronized (this) {
                n2Var = this.f70894d;
                if (n2Var == null) {
                    n2Var = new n2();
                    this.f70894d = n2Var;
                }
            }
        }
        return (n2) n2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return o2.f70859a;
            case "onProcess":
                return p2.f70879a;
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
        return "provider ".concat(n2.class.getName());
    }
}
