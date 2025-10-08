package com.tencent.mm.plugin.appbrand.v8_snapshot;

/* loaded from: classes5.dex */
public enum s1 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f85570d = null;

    s1() {
    }

    @Override // zq.q
    public Object get() {
        Object q1Var = this.f85570d;
        if (q1Var == null) {
            synchronized (this) {
                q1Var = this.f85570d;
                if (q1Var == null) {
                    q1Var = new q1();
                    this.f85570d = q1Var;
                }
            }
        }
        return (q1) q1Var;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r1.f85562a;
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
        return "provider ".concat(q1.class.getName());
    }
}
