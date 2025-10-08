package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes6.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70929d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f70929d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f70929d;
                if (obj == null) {
                    obj = p.f70870d;
                    this.f70929d = obj;
                }
            }
        }
        return (p) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return r.f70904a;
            case "onProcess":
                return s.f70910a;
            case "creator":
                return q.class;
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
        return "provider ".concat(p.class.getName());
    }
}
