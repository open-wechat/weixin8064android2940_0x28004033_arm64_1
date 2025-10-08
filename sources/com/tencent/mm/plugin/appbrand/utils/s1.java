package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes5.dex */
public enum s1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85300d = null;

    s1() {
    }

    @Override // zq.q
    public Object get() {
        Object p1Var = this.f85300d;
        if (p1Var == null) {
            synchronized (this) {
                p1Var = this.f85300d;
                if (p1Var == null) {
                    p1Var = new p1();
                    this.f85300d = p1Var;
                }
            }
        }
        return (p1) p1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return q1.f85278a;
            case "onProcess":
                return r1.f85287a;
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
        return "provider ".concat(p1.class.getName());
    }
}
