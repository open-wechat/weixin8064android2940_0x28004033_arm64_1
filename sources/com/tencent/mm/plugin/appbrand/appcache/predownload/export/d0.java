package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

/* loaded from: classes6.dex */
public enum d0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71390d = null;

    d0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f71390d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f71390d;
                if (obj == null) {
                    obj = z.f71443d;
                    this.f71390d = obj;
                }
            }
        }
        return (z) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return b0.f71381a;
            case "onProcess":
                return c0.f71382a;
            case "creator":
                return a0.class;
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
        return "provider ".concat(z.class.getName());
    }
}
