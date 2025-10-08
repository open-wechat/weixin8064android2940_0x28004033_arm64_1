package com.tencent.mm.plugin.biz;

/* loaded from: classes.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f88482d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f88482d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f88482d;
                if (wVar == null) {
                    wVar = new w();
                    this.f88482d = wVar;
                }
            }
        }
        return (w) wVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x.f88479a;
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
        return "provider ".concat(w.class.getName());
    }
}
