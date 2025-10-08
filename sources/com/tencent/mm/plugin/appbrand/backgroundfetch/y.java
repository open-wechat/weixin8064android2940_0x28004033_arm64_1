package com.tencent.mm.plugin.appbrand.backgroundfetch;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72490d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f72490d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f72490d;
                if (vVar == null) {
                    vVar = new v();
                    this.f72490d = vVar;
                }
            }
        }
        return (v) vVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return w.f72484a;
            case "onProcess":
                return x.f72485a;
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
        return "provider ".concat(v.class.getName());
    }
}
