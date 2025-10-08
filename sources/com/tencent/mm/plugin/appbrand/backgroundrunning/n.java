package com.tencent.mm.plugin.appbrand.backgroundrunning;

/* loaded from: classes6.dex */
public enum n implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72568d = null;

    n() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f72568d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f72568d;
                if (kVar == null) {
                    kVar = new k();
                    this.f72568d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return l.f72563a;
            case "onProcess":
                return m.f72564a;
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
        return "provider ".concat(k.class.getName());
    }
}
