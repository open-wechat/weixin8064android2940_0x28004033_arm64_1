package com.tencent.luggage.sdk.jsapi.component.service;

/* loaded from: classes.dex */
public enum w1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f29062d = null;

    w1() {
    }

    @Override // zq.q
    public Object get() {
        Object v1Var = this.f29062d;
        if (v1Var == null) {
            synchronized (this) {
                v1Var = this.f29062d;
                if (v1Var == null) {
                    v1Var = new v1();
                    this.f29062d = v1Var;
                }
            }
        }
        return (v1) v1Var;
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
        return "provider ".concat(v1.class.getName());
    }
}
