package es;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f223330d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f223330d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f223330d;
                if (tVar == null) {
                    tVar = new t();
                    this.f223330d = tVar;
                }
            }
        }
        return (t) tVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return u.f223327a;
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
        return Objects.equals(obj, 4);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(t.class.getName());
    }
}
