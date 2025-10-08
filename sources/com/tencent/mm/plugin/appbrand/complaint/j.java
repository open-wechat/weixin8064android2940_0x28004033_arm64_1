package com.tencent.mm.plugin.appbrand.complaint;

/* loaded from: classes6.dex */
public enum j implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72768d = null;

    j() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f72768d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f72768d;
                if (obj == null) {
                    obj = f.f72761d;
                    this.f72768d = obj;
                }
            }
        }
        return (f) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return h.f72764a;
            case "onProcess":
                return i.f72765a;
            case "creator":
                return g.class;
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
        return "provider ".concat(f.class.getName());
    }
}
