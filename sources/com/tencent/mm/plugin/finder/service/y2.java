package com.tencent.mm.plugin.finder.service;

/* loaded from: classes5.dex */
public enum y2 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118822d = null;

    y2() {
    }

    @Override // zq.q
    public Object get() {
        Object w2Var = this.f118822d;
        if (w2Var == null) {
            synchronized (this) {
                w2Var = this.f118822d;
                if (w2Var == null) {
                    w2Var = new w2();
                    this.f118822d = w2Var;
                }
            }
        }
        return (w2) w2Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x2.f118813a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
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
        return "provider ".concat(w2.class.getName());
    }
}
