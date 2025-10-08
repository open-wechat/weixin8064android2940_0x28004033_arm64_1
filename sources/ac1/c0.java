package ac1;

/* loaded from: classes5.dex */
public enum c0 implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f2275d = null;

    c0() {
    }

    @Override // zq.q
    public Object get() {
        Object zVar = this.f2275d;
        if (zVar == null) {
            synchronized (this) {
                zVar = this.f2275d;
                if (zVar == null) {
                    zVar = new z();
                    this.f2275d = zVar;
                }
            }
        }
        return (z) zVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return a0.f2266a;
            case "onProcess":
                return b0.f2271a;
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
        return "provider ".concat(z.class.getName());
    }
}
