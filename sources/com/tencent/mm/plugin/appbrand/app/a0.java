package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70658d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object xVar = this.f70658d;
        if (xVar == null) {
            synchronized (this) {
                xVar = this.f70658d;
                if (xVar == null) {
                    xVar = new x();
                    this.f70658d = xVar;
                }
            }
        }
        return (x) xVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return y.f70984a;
            case "onProcess":
                return z.f71000a;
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
        return "provider ".concat(x.class.getName());
    }
}
