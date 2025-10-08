package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes5.dex */
public enum b9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71078d = null;

    b9() {
    }

    @Override // zq.q
    public Object get() {
        Object y8Var = this.f71078d;
        if (y8Var == null) {
            synchronized (this) {
                y8Var = this.f71078d;
                if (y8Var == null) {
                    y8Var = new y8();
                    this.f71078d = y8Var;
                }
            }
        }
        return (y8) y8Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return z8.f71692a;
            case "onProcess":
                return a9.f71064a;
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
        return "provider ".concat(y8.class.getName());
    }
}
