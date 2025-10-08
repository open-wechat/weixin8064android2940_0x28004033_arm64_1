package my2;

/* loaded from: classes6.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f307779d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f307779d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f307779d;
                if (vVar == null) {
                    vVar = new v();
                    this.f307779d = vVar;
                }
            }
        }
        return (v) vVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "dependencies":
                return w.f307775a;
            case "onProcess":
                return x.f307776a;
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
        return "provider ".concat(v.class.getName());
    }
}
