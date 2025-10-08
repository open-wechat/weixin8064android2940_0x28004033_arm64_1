package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes6.dex */
public enum ia implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f71207d = null;

    ia() {
    }

    @Override // zq.q
    public Object get() {
        Object daVar = this.f71207d;
        if (daVar == null) {
            synchronized (this) {
                daVar = this.f71207d;
                if (daVar == null) {
                    daVar = new da();
                    this.f71207d = daVar;
                }
            }
        }
        return (da) daVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return ga.f71162a;
            case "onProcess":
                return ha.f71187a;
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
        return "provider ".concat(da.class.getName());
    }
}
