package v35;

/* loaded from: classes5.dex */
public enum y implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f378106d = null;

    y() {
    }

    @Override // zq.q
    public Object get() {
        Object wVar = this.f378106d;
        if (wVar == null) {
            synchronized (this) {
                wVar = this.f378106d;
                if (wVar == null) {
                    wVar = new w();
                    this.f378106d = wVar;
                }
            }
        }
        return (w) wVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return x.f378103a;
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
        return "provider ".concat(w.class.getName());
    }
}
