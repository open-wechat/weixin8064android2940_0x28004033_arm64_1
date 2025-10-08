package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum u9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70958d = null;

    u9() {
    }

    @Override // zq.q
    public Object get() {
        Object l9Var = this.f70958d;
        if (l9Var == null) {
            synchronized (this) {
                l9Var = this.f70958d;
                if (l9Var == null) {
                    l9Var = new l9();
                    this.f70958d = l9Var;
                }
            }
        }
        return (l9) l9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return t9.f70938a;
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
        return "provider ".concat(l9.class.getName());
    }
}
