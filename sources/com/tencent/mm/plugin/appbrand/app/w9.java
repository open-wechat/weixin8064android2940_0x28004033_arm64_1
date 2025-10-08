package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public enum w9 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f70979d = null;

    w9() {
    }

    @Override // zq.q
    public Object get() {
        Object m9Var = this.f70979d;
        if (m9Var == null) {
            synchronized (this) {
                m9Var = this.f70979d;
                if (m9Var == null) {
                    m9Var = new m9();
                    this.f70979d = m9Var;
                }
            }
        }
        return (m9) m9Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return v9.f70963a;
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
        return "provider ".concat(m9.class.getName());
    }
}
