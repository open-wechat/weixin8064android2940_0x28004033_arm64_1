package do4;

import zq.q;

/* loaded from: classes5.dex */
public enum l implements q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f215191d = null;

    l() {
    }

    @Override // zq.q
    public Object get() {
        Object jVar = this.f215191d;
        if (jVar == null) {
            synchronized (this) {
                jVar = this.f215191d;
                if (jVar == null) {
                    jVar = new j();
                    this.f215191d = jVar;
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
                return k.f215188a;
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
