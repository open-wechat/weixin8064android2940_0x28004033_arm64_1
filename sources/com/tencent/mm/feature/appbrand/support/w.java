package com.tencent.mm.feature.appbrand.support;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f62022d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f62022d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f62022d;
                if (tVar == null) {
                    tVar = new t();
                    this.f62022d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return u.f62014a;
            case "onProcess":
                return v.f62016a;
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
        return "provider ".concat(t.class.getName());
    }
}
