package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum j2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70801d = null;

    j2() {
    }

    @Override // zq.q
    public Object get() {
        Object g2Var = this.f70801d;
        if (g2Var == null) {
            synchronized (this) {
                g2Var = this.f70801d;
                if (g2Var == null) {
                    g2Var = new g2();
                    this.f70801d = g2Var;
                }
            }
        }
        return (g2) g2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return h2.f70771a;
            case "onProcess":
                return i2.f70790a;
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
        return "provider ".concat(g2.class.getName());
    }
}
