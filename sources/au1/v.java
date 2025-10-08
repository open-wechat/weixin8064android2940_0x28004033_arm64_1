package au1;

/* loaded from: classes.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public volatile Object f9286d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object uVar = this.f9286d;
        if (uVar == null) {
            synchronized (this) {
                uVar = this.f9286d;
                if (uVar == null) {
                    uVar = new u();
                    this.f9286d = uVar;
                }
            }
        }
        return (u) uVar;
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
        return "provider ".concat(u.class.getName());
    }
}
