package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes5.dex */
public enum e0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72015d = null;

    e0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f72015d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f72015d;
                if (zVar == null) {
                    zVar = new z();
                    this.f72015d = zVar;
                }
            }
        }
        return (z) zVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return c0.f71989a;
            case "onProcess":
                return d0.f72004a;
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
        return "provider ".concat(z.class.getName());
    }
}
