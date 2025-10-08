package com.tencent.mm.wexnet;

/* loaded from: classes.dex */
public enum t implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f201000d = null;

    t() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f201000d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f201000d;
                if (sVar == null) {
                    sVar = new s();
                    this.f201000d = sVar;
                }
            }
        }
        return (s) sVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        if (str.equals("creator")) {
            return Void.class;
        }
        return null;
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
        return "provider ".concat(s.class.getName());
    }
}
