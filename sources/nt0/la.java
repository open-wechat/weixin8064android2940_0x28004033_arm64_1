package nt0;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum la implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314327d = null;

    la() {
    }

    @Override // zq.q
    public Object get() {
        Object jaVar = this.f314327d;
        if (jaVar == null) {
            synchronized (this) {
                jaVar = this.f314327d;
                if (jaVar == null) {
                    jaVar = new ja();
                    this.f314327d = jaVar;
                }
            }
        }
        return (ja) jaVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return ka.f314305a;
            case "creator":
                return Void.class;
            case "accountAware":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, "secmsg");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(ja.class.getName());
    }
}
