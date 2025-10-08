package wz0;

import java.util.Objects;

/* loaded from: classes.dex */
public enum m implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f418235d = null;

    m() {
    }

    @Override // zq.q
    public Object get() {
        Object kVar = this.f418235d;
        if (kVar == null) {
            synchronized (this) {
                kVar = this.f418235d;
                if (kVar == null) {
                    kVar = new k();
                    this.f418235d = kVar;
                }
            }
        }
        return (k) kVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return l.f418232a;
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
        return Objects.equals(obj, "unavailable_account_tip");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(k.class.getName());
    }
}
