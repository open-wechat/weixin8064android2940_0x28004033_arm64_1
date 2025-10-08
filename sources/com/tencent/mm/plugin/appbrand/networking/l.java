package com.tencent.mm.plugin.appbrand.networking;

/* loaded from: classes5.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f81118d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f81118d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f81118d;
                if (eVar == null) {
                    eVar = new e();
                    this.f81118d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k.f81115a;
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
        return "provider ".concat(e.class.getName());
    }
}
