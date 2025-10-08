package bf1;

/* loaded from: classes5.dex */
public enum h implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f15024d = null;

    h() {
    }

    @Override // zq.q
    public Object get() {
        Object eVar = this.f15024d;
        if (eVar == null) {
            synchronized (this) {
                eVar = this.f15024d;
                if (eVar == null) {
                    eVar = new e();
                    this.f15024d = eVar;
                }
            }
        }
        return (e) eVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return f.f15020a;
            case "onProcess":
                return g.f15021a;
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
        return "provider ".concat(e.class.getName());
    }
}
