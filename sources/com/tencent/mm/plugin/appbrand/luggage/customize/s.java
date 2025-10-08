package com.tencent.mm.plugin.appbrand.luggage.customize;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f80643d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f80643d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f80643d;
                if (obj == null) {
                    obj = p.f80638d;
                    this.f80643d = obj;
                }
            }
        }
        return (p) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r.f80640a;
            case "creator":
                return q.class;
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
        return "provider ".concat(p.class.getName());
    }
}
