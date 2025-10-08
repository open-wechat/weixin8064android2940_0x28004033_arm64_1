package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes5.dex */
public enum w6 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71627d = null;

    w6() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f71627d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f71627d;
                if (obj == null) {
                    obj = t6.f71566d;
                    this.f71627d = obj;
                }
            }
        }
        return (t6) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v6.f71602a;
            case "creator":
                return u6.class;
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
        return "provider ".concat(t6.class.getName());
    }
}
