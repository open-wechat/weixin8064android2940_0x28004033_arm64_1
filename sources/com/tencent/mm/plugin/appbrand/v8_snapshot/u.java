package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes5.dex */
public enum u implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85579d = null;

    u() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f85579d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f85579d;
                if (rVar == null) {
                    rVar = new r();
                    this.f85579d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return s.f85566a;
            case "onProcess":
                return t.f85574a;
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
        return "provider ".concat(r.class.getName());
    }
}
