package b63;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum s implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f12803d = null;

    s() {
    }

    @Override // zq.q
    public Object get() {
        Object qVar = this.f12803d;
        if (qVar == null) {
            synchronized (this) {
                qVar = this.f12803d;
                if (qVar == null) {
                    qVar = new q();
                    this.f12803d = qVar;
                }
            }
        }
        return (q) qVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return r.f12800a;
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
        return Objects.equals(obj, "tmpl_type_profile");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(q.class.getName());
    }
}
