package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes.dex */
public enum b2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f28901d = null;

    b2() {
    }

    @Override // zq.q
    public Object get() {
        Object a2Var = this.f28901d;
        if (a2Var == null) {
            synchronized (this) {
                a2Var = this.f28901d;
                if (a2Var == null) {
                    a2Var = new a2();
                    this.f28901d = a2Var;
                }
            }
        }
        return (a2) a2Var;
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
        return "provider ".concat(a2.class.getName());
    }
}
