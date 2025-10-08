package com.tencent.mm.udr;

/* loaded from: classes.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f184942d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object x0Var = this.f184942d;
        if (x0Var == null) {
            synchronized (this) {
                x0Var = this.f184942d;
                if (x0Var == null) {
                    x0Var = new x0();
                    this.f184942d = x0Var;
                }
            }
        }
        return (x0) x0Var;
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
        return "provider ".concat(x0.class.getName());
    }
}
