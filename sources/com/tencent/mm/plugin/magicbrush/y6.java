package com.tencent.mm.plugin.magicbrush;

/* loaded from: classes.dex */
public enum y6 implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f139444d = null;

    y6() {
    }

    @Override // zq.q
    public Object get() {
        Object x6Var = this.f139444d;
        if (x6Var == null) {
            synchronized (this) {
                x6Var = this.f139444d;
                if (x6Var == null) {
                    x6Var = new x6();
                    this.f139444d = x6Var;
                }
            }
        }
        return (x6) x6Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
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
        return "provider ".concat(x6.class.getName());
    }
}
