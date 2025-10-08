package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum a9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70685d = null;

    a9() {
    }

    @Override // zq.q
    public Object get() {
        Object x8Var = this.f70685d;
        if (x8Var == null) {
            synchronized (this) {
                x8Var = this.f70685d;
                if (x8Var == null) {
                    x8Var = new x8();
                    this.f70685d = x8Var;
                }
            }
        }
        return (x8) x8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return y8.f70996a;
            case "onProcess":
                return z8.f71004a;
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
        return "provider ".concat(x8.class.getName());
    }
}
