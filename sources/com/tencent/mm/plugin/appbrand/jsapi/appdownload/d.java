package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f74487d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object bVar = this.f74487d;
        if (bVar == null) {
            synchronized (this) {
                bVar = this.f74487d;
                if (bVar == null) {
                    bVar = new b();
                    this.f74487d = bVar;
                }
            }
        }
        return (b) bVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return c.f74481a;
            case "creator":
                return Void.class;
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
        return "provider ".concat(b.class.getName());
    }
}
