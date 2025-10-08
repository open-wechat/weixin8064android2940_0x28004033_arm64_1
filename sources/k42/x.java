package k42;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f286239d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f286239d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f286239d;
                if (obj == null) {
                    obj = u.f286231d;
                    this.f286239d = obj;
                }
            }
        }
        return (u) obj;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w.f286236a;
            case "creator":
                return v.class;
            case "accountAware":
                return Boolean.FALSE;
            default:
                return null;
        }
    }

    @Override // zq.q
    public boolean hasKey(Object obj) {
        return Objects.equals(obj, 70001L);
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(u.class.getName());
    }
}
