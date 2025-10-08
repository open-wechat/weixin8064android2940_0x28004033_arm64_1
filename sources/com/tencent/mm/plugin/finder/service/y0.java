package com.tencent.mm.plugin.finder.service;

/* loaded from: classes5.dex */
public enum y0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f118817d = null;

    y0() {
    }

    @Override // zq.q
    public Object get() {
        Object w0Var = this.f118817d;
        if (w0Var == null) {
            synchronized (this) {
                w0Var = this.f118817d;
                if (w0Var == null) {
                    w0Var = new w0();
                    this.f118817d = w0Var;
                }
            }
        }
        return (w0) w0Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x0.f118809a;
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
        return "provider ".concat(w0.class.getName());
    }
}
