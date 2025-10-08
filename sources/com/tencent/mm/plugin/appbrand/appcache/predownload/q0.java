package com.tencent.mm.plugin.appbrand.appcache.predownload;

/* loaded from: classes6.dex */
public enum q0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71491d = null;

    q0() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f71491d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f71491d;
                if (obj == null) {
                    obj = m0.f71471d;
                    this.f71491d = obj;
                }
            }
        }
        return (m0) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return o0.f71486a;
            case "onProcess":
                return p0.f71487a;
            case "creator":
                return n0.class;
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
        return "provider ".concat(m0.class.getName());
    }
}
