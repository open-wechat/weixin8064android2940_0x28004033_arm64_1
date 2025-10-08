package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes6.dex */
public enum o implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f72124d = null;

    o() {
    }

    @Override // zq.q
    public Object get() {
        Object lVar = this.f72124d;
        if (lVar == null) {
            synchronized (this) {
                lVar = this.f72124d;
                if (lVar == null) {
                    lVar = new l();
                    this.f72124d = lVar;
                }
            }
        }
        return (l) lVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return m.f72107a;
            case "onProcess":
                return n.f72114a;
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
        return "provider ".concat(l.class.getName());
    }
}
