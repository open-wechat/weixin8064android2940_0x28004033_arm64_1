package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes5.dex */
public enum a5 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71056d = null;

    a5() {
    }

    @Override // zq.q
    public Object get() {
        Object y4Var = this.f71056d;
        if (y4Var == null) {
            synchronized (this) {
                y4Var = this.f71056d;
                if (y4Var == null) {
                    y4Var = new y4();
                    this.f71056d = y4Var;
                }
            }
        }
        return (y4) y4Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z4.f71688a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.FALSE;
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
        return "provider ".concat(y4.class.getName());
    }
}
