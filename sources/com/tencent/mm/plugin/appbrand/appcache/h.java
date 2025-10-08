package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes6.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71167d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f71167d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f71167d;
                if (eVar == null) {
                    eVar = new e();
                    this.f71167d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return f.f71136a;
            case "onProcess":
                return g.f71154a;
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
        return "provider ".concat(e.class.getName());
    }
}
