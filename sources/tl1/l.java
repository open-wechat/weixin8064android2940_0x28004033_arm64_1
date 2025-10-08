package tl1;

/* loaded from: classes5.dex */
public enum l implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f365406d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f365406d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f365406d;
                if (jVar == null) {
                    jVar = new j();
                    this.f365406d = jVar;
                }
            }
        }
        return (j) jVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return k.f365403a;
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
        return "provider ".concat(j.class.getName());
    }
}
