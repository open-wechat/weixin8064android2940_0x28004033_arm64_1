package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

/* loaded from: classes6.dex */
public enum a1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71379d = null;

    a1() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f71379d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f71379d;
                if (obj == null) {
                    obj = w0.f71438d;
                    this.f71379d = obj;
                }
            }
        }
        return (w0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return y0.f71442a;
            case "onProcess":
                return z0.f71444a;
            case "creator":
                return x0.class;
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
