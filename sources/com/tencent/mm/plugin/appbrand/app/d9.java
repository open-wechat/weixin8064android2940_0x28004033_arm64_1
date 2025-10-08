package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum d9 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f70717d = null;

    d9() {
    }

    @Override // zq.q
    public Object get() {
        Object b8Var = this.f70717d;
        if (b8Var == null) {
            synchronized (this) {
                b8Var = this.f70717d;
                if (b8Var == null) {
                    b8Var = new b8();
                    this.f70717d = b8Var;
                }
            }
        }
        return (b8) b8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return b9.f70691a;
            case "onProcess":
                return c9.f70706a;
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
        return "provider ".concat(b8.class.getName());
    }
}
