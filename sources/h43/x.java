package h43;

import java.util.Objects;

/* loaded from: classes.dex */
public enum x implements zq.q {
    INSTANCE;


    /* renamed from: d */
    public volatile Object f259046d = null;

    x() {
    }

    @Override // zq.q
    public Object get() {
        Object vVar = this.f259046d;
        if (vVar == null) {
            synchronized (this) {
                vVar = this.f259046d;
                if (vVar == null) {
                    vVar = new v();
                    this.f259046d = vVar;
                }
            }
        }
        return (v) vVar;
    }

    @Override // zq.q
    public Object getQualifierAttribute(String str) {
        str.getClass();
        switch (str) {
            case "onProcess":
                return w.f259043a;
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
        return Objects.equals(obj, "link_massend_url");
    }

    @Override // zq.q
    public boolean hasNoKeys() {
        return false;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "provider ".concat(v.class.getName());
    }
}
