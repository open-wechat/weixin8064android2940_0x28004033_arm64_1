package com.tencent.mm.plugin.appbrand.task.preload;

/* loaded from: classes5.dex */
public enum a0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f83924d = null;

    a0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f83924d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f83924d;
                if (yVar == null) {
                    yVar = new y();
                    this.f83924d = yVar;
                }
            }
        }
        return (y) yVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return z.f83950a;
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
        return "provider ".concat(y.class.getName());
    }
}
