package bw1;

import zq.q;

/* loaded from: classes.dex */
public enum i implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f18583d = null;

    i() {
    }

    @Override // zq.q
    public Object get() {
        Object hVar = this.f18583d;
        if (hVar == null) {
            synchronized (this) {
                hVar = this.f18583d;
                if (hVar == null) {
                    hVar = new h();
                    this.f18583d = hVar;
                }
            }
        }
        return (h) hVar;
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
        return "provider ".concat(h.class.getName());
    }
}
