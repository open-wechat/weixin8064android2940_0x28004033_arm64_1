package vz0;

import java.util.Objects;

/* loaded from: classes.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f387273d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f387273d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f387273d;
                if (tVar == null) {
                    tVar = new t();
                    this.f387273d = tVar;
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
                return u.f387270a;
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
        return Objects.equals(obj, "link_unavailable_tips_url");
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
