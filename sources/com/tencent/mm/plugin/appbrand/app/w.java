package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum w implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70966d = null;

    w() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f70966d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f70966d;
                if (lVar == null) {
                    lVar = new l();
                    this.f70966d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return u.f70939a;
            case "onProcess":
                return v.f70959a;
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
        return "provider ".concat(l.class.getName());
    }
}
