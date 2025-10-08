package com.tencent.mm.plugin.appbrand.ui.banner;

/* loaded from: classes5.dex */
public enum d implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f84372d = null;

    d() {
    }

    @Override // zq.q
    public Object get() {
        Object aVar = this.f84372d;
        if (aVar == null) {
            synchronized (this) {
                aVar = this.f84372d;
                if (aVar == null) {
                    aVar = new a();
                    this.f84372d = aVar;
                }
            }
        }
        return (a) aVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return b.f84368a;
            case "onProcess":
                return c.f84369a;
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
        return "provider ".concat(a.class.getName());
    }
}
