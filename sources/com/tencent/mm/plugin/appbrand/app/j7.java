package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum j7 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70804d = null;

    j7() {
    }

    @Override // zq.q
    public Object get() {
        Object h7Var = this.f70804d;
        if (h7Var == null) {
            synchronized (this) {
                h7Var = this.f70804d;
                if (h7Var == null) {
                    h7Var = new h7();
                    this.f70804d = h7Var;
                }
            }
        }
        return (h7) h7Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return i7.f70797a;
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
        return "provider ".concat(h7.class.getName());
    }
}
