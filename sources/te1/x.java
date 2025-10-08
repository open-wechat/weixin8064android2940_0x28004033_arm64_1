package te1;

import java.util.Objects;

/* loaded from: classes5.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f363844d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object obj = this.f363844d;
        if (obj == null) {
            synchronized (this) {
                obj = this.f363844d;
                if (obj == null) {
                    obj = u.f363840d;
                    this.f363844d = obj;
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
                return w.f363841a;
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
        return Objects.equals(obj, "WxaNativeVoipNotify");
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
