package com.tencent.mm.plugin.appbrand.backgroundrunning;

/* loaded from: classes6.dex */
public enum e1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72552d = null;

    e1() {
    }

    @Override // zq.q
    public Object get() {
        Object b1Var = this.f72552d;
        if (b1Var == null) {
            synchronized (this) {
                b1Var = this.f72552d;
                if (b1Var == null) {
                    b1Var = new b1();
                    this.f72552d = b1Var;
                }
            }
        }
        return (b1) b1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return c1.f72545a;
            case "onProcess":
                return d1.f72547a;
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
        return "provider ".concat(b1.class.getName());
    }
}
