package xt;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f427586d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object sVar = this.f427586d;
        if (sVar == null) {
            synchronized (this) {
                sVar = this.f427586d;
                if (sVar == null) {
                    sVar = new s();
                    this.f427586d = sVar;
                }
            }
        }
        return (s) sVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return t.f427579a;
            case "onProcess":
                return u.f427583a;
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
        return "provider ".concat(s.class.getName());
    }
}
