package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum sa implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70926d = null;

    sa() {
    }

    @Override // zq.q
    public Object get() {
        Object paVar = this.f70926d;
        if (paVar == null) {
            synchronized (this) {
                paVar = this.f70926d;
                if (paVar == null) {
                    paVar = new pa();
                    this.f70926d = paVar;
                }
            }
        }
        return (pa) paVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return qa.f70903a;
            case "onProcess":
                return ra.f70909a;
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
        return "provider ".concat(pa.class.getName());
    }
}
