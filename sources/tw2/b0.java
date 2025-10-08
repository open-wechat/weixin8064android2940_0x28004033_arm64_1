package tw2;

/* loaded from: classes5.dex */
public enum b0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f367477d = null;

    b0() {
    }

    @Override // zq.q
    public Object get() {
        Object yVar = this.f367477d;
        if (yVar == null) {
            synchronized (this) {
                yVar = this.f367477d;
                if (yVar == null) {
                    yVar = new y();
                    this.f367477d = yVar;
                }
            }
        }
        return (y) yVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return z.f367525a;
            case "onProcess":
                return a0.f367473a;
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
        return "provider ".concat(y.class.getName());
    }
}
