package com.tencent.mm.feature.app.extension;

/* loaded from: classes5.dex */
public enum c1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f61886d = null;

    c1() {
    }

    @Override // zq.q
    public Object get() {
        Object a1Var = this.f61886d;
        if (a1Var == null) {
            synchronized (this) {
                a1Var = this.f61886d;
                if (a1Var == null) {
                    a1Var = new a1();
                    this.f61886d = a1Var;
                }
            }
        }
        return (a1) a1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return b1.f61879a;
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
        return "provider ".concat(a1.class.getName());
    }
}
