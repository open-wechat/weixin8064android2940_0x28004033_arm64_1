package hd2;

/* loaded from: classes.dex */
public enum k implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f260651d = null;

    k() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f260651d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f260651d;
                if (jVar == null) {
                    jVar = new j();
                    this.f260651d = jVar;
                }
            }
        }
        return (j) jVar;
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
        return "provider ".concat(j.class.getName());
    }
}
