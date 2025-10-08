package com.tencent.mm.plugin.base.stub;

/* loaded from: classes.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f88375d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object rVar = this.f88375d;
        if (rVar == null) {
            synchronized (this) {
                rVar = this.f88375d;
                if (rVar == null) {
                    rVar = new r();
                    this.f88375d = rVar;
                }
            }
        }
        return (r) rVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return s.f88369a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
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
