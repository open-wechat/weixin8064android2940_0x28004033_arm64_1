package com.tencent.mm.plugin.appbrand.launching;

/* loaded from: classes6.dex */
public enum rc implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f80271d = null;

    rc() {
    }

    @Override // zq.q
    public Object get() {
        Object ocVar = this.f80271d;
        if (ocVar == null) {
            synchronized (this) {
                ocVar = this.f80271d;
                if (ocVar == null) {
                    ocVar = new oc();
                    this.f80271d = ocVar;
                }
            }
        }
        return (oc) ocVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return pc.f80059a;
            case "onProcess":
                return qc.f80213a;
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
        return "provider ".concat(oc.class.getName());
    }
}
