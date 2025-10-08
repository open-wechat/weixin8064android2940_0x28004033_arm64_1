package nt0;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum pc implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f314428d = null;

    pc() {
    }

    @Override // zq.q
    public Object get() {
        Object ncVar = this.f314428d;
        if (ncVar == null) {
            synchronized (this) {
                ncVar = this.f314428d;
                if (ncVar == null) {
                    ncVar = new nc();
                    this.f314428d = ncVar;
                }
            }
        }
        return (nc) ncVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return oc.f314389a;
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
        return Objects.equals(obj, -1879048175);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(nc.class.getName());
    }
}
