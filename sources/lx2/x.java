package lx2;

/* loaded from: classes6.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f301285d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f301285d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f301285d;
                if (uVar == null) {
                    uVar = new u();
                    this.f301285d = uVar;
                }
            }
        }
        return (u) uVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return v.f301281a;
            case "onProcess":
                return w.f301282a;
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
        return "provider ".concat(u.class.getName());
    }
}
