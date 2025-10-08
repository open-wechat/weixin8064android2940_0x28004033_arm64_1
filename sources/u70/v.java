package u70;

import java.util.Objects;

/* loaded from: classes.dex */
public enum v implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f370658d = null;

    v() {
    }

    @Override // zq.q
    public Object get() {
        Object tVar = this.f370658d;
        if (tVar == null) {
            synchronized (this) {
                tVar = this.f370658d;
                if (tVar == null) {
                    tVar = new t();
                    this.f370658d = tVar;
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
                return u.f370648a;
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
        return Objects.equals(obj, "link_recommend_remark_open_image");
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
